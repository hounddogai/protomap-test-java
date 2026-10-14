package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalException item = RenewalExceptions.newRenewalException("code-918", "title-560");
        RenewalExceptionView view = RenewalExceptionViews.toRenewalExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalExceptionViews.toRenewalExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
