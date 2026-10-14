package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("code-307", "name-632");
        RightOfUseExceptionView view = RightOfUseExceptionViews.toRightOfUseExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseExceptionViews.toRightOfUseExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
