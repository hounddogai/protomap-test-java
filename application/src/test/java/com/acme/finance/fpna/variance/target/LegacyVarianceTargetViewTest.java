package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyVarianceTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("code-830", "name-956");
        LegacyVarianceTargetView view = LegacyVarianceTargetViews.toLegacyVarianceTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyVarianceTargetViews.toLegacyVarianceTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
