package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NavExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NavException item = NavExceptions.newNavException("code-6", "name-556");
        NavExceptionView view = NavExceptionViews.toNavExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NavExceptionViews.toNavExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
