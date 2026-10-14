package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseException item = LeaseExceptions.newLeaseException("code-324", "title-114");
        LeaseExceptionView view = LeaseExceptionViews.toLeaseExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseExceptionViews.toLeaseExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
