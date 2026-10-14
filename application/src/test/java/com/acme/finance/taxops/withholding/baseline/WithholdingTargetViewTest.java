package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingTarget item = WithholdingTargets.newWithholdingTarget("code-906", "name-30");
        WithholdingTargetView view = WithholdingTargetViews.toWithholdingTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingTargetViews.toWithholdingTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
