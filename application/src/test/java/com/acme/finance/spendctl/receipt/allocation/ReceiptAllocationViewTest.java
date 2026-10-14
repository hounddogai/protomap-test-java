package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReceiptAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReceiptAllocation item = ReceiptAllocations.newReceiptAllocation("code-213", "title-497");
        ReceiptAllocationView view = ReceiptAllocationViews.toReceiptAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReceiptAllocationViews.toReceiptAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
