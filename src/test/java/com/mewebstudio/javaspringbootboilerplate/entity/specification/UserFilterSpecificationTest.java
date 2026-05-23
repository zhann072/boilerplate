package com.mewebstudio.javaspringbootboilerplate.entity.specification;

import com.mewebstudio.javaspringbootboilerplate.entity.User;
import com.mewebstudio.javaspringbootboilerplate.entity.specification.criteria.UserCriteria;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@Tag("unit")
@ExtendWith(MockitoExtension.class)
@DisplayName("Unit tests for UserFilterSpecification")
class UserFilterSpecificationTest {
    @Mock
    private Root<User> root;

    @Mock
    private CriteriaQuery<Object> query;

    @Mock
    private CriteriaBuilder builder;

    @Mock
    private Predicate predicate;

    @Mock
    private Predicate restriction;

    @Mock
    private Path<Object> emailVerifiedAtPath;

    @Test
    @DisplayName("When isEmailActivated is true then filter by non-null emailVerifiedAt")
    void givenIsEmailActivatedTrue_whenToPredicate_thenUseIsNotNull() {
        UserCriteria criteria = UserCriteria.builder().isEmailActivated(true).build();
        UserFilterSpecification specification = new UserFilterSpecification(criteria);
        when(root.get("emailVerifiedAt")).thenReturn(emailVerifiedAtPath);
        when(builder.isNotNull(emailVerifiedAtPath)).thenReturn(predicate);
        when(query.where(predicate)).thenReturn(query);
        when(query.distinct(true)).thenReturn(query);
        when(query.getRestriction()).thenReturn(restriction);

        Predicate result = specification.toPredicate(root, query, builder);

        verify(builder).isNotNull(emailVerifiedAtPath);
        verify(builder, never()).isNull(emailVerifiedAtPath);
        assertEquals(restriction, result);
    }

    @Test
    @DisplayName("When isEmailActivated is false then filter by null emailVerifiedAt")
    void givenIsEmailActivatedFalse_whenToPredicate_thenUseIsNull() {
        UserCriteria criteria = UserCriteria.builder().isEmailActivated(false).build();
        UserFilterSpecification specification = new UserFilterSpecification(criteria);
        when(root.get("emailVerifiedAt")).thenReturn(emailVerifiedAtPath);
        when(builder.isNull(emailVerifiedAtPath)).thenReturn(predicate);
        when(query.where(predicate)).thenReturn(query);
        when(query.distinct(true)).thenReturn(query);
        when(query.getRestriction()).thenReturn(restriction);

        Predicate result = specification.toPredicate(root, query, builder);

        verify(builder).isNull(emailVerifiedAtPath);
        verify(builder, never()).isNotNull(emailVerifiedAtPath);
        assertEquals(restriction, result);
    }
}
