package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("code-314", "name-372");
        RightOfUseTargetView view = RightOfUseTargetViews.toRightOfUseTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseTargetViews.toRightOfUseTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
