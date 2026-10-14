package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CashPositionAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("code-288", "label-812");
        CashPositionAllocationView view = CashPositionAllocationViews.toCashPositionAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CashPositionAllocationViews.toCashPositionAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
