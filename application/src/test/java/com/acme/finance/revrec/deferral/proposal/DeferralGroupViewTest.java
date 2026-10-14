package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralGroup item = DeferralGroups.newDeferralGroup("code-109", "name-22");
        DeferralGroupView view = DeferralGroupViews.toDeferralGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralGroupViews.toDeferralGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
