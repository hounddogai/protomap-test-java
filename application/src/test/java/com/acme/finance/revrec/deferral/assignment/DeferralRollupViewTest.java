package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralRollup item = DeferralRollups.newDeferralRollup("code-557", "label-563");
        DeferralRollupView view = DeferralRollupViews.toDeferralRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralRollupViews.toDeferralRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
