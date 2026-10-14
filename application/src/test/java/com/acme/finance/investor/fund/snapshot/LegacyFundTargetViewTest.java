package com.acme.finance.investor.fund.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyFundTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("code-278", "label-208");
        LegacyFundTargetView view = LegacyFundTargetViews.toLegacyFundTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyFundTargetViews.toLegacyFundTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
