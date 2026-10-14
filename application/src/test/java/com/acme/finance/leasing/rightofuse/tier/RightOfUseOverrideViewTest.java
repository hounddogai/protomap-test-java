package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("code-444", "label-223");
        RightOfUseOverrideView view = RightOfUseOverrideViews.toRightOfUseOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseOverrideViews.toRightOfUseOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
