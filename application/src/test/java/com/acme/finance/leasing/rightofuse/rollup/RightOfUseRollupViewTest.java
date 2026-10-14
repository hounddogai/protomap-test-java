package com.acme.finance.leasing.rightofuse.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("code-621", "label-108");
        RightOfUseRollupView view = RightOfUseRollupViews.toRightOfUseRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseRollupViews.toRightOfUseRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
