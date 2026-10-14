package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientCashPositionTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("code-780", "label-784");
        LenientCashPositionTargetView view = LenientCashPositionTargetViews.toLenientCashPositionTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientCashPositionTargetViews.toLenientCashPositionTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
