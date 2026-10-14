package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingException item = FilingExceptions.newFilingException("code-481", "label-384");
        FilingExceptionView view = FilingExceptionViews.toFilingExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingExceptionViews.toFilingExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
