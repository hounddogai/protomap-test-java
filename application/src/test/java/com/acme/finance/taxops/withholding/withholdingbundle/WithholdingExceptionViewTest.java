package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingException item = WithholdingExceptions.newWithholdingException("code-849", "label-577");
        WithholdingExceptionView view = WithholdingExceptionViews.toWithholdingExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingExceptionViews.toWithholdingExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
