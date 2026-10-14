package com.acme.finance.revrec.deferral.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("code-205", "title-540");
        DeferralAllocationView view = DeferralAllocationViews.toDeferralAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralAllocationViews.toDeferralAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
