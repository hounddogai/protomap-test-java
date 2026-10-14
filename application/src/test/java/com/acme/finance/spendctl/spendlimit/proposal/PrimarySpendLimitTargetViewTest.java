package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimarySpendLimitTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimarySpendLimitTarget item = PrimarySpendLimitTargets.newPrimarySpendLimitTarget("code-375", "title-134");
        PrimarySpendLimitTargetView view = PrimarySpendLimitTargetViews.toPrimarySpendLimitTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimarySpendLimitTargetViews.toPrimarySpendLimitTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
