package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalDeferralGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalDeferralGroup item = GlobalDeferralGroups.newGlobalDeferralGroup("code-918", "label-87");
        GlobalDeferralGroupView view = GlobalDeferralGroupViews.toGlobalDeferralGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalDeferralGroupViews.toGlobalDeferralGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
