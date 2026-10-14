package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("code-938", "label-491");
        ReceiptMappingView view = ReceiptMappingViews.toReceiptMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptMappingViews.toReceiptMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
