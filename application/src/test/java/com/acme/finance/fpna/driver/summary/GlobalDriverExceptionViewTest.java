package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalDriverExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("code-569", "title-157");
        GlobalDriverExceptionView view = GlobalDriverExceptionViews.toGlobalDriverExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalDriverExceptionViews.toGlobalDriverExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
