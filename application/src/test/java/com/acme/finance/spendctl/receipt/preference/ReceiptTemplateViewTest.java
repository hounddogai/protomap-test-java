package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptTemplate item = ReceiptTemplates.newReceiptTemplate("code-171", "label-434");
        ReceiptTemplateView view = ReceiptTemplateViews.toReceiptTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptTemplateViews.toReceiptTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
