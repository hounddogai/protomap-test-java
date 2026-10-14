package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("code-144", "title-872");
        PrimaryRightOfUseOverrideView view = PrimaryRightOfUseOverrideViews.toPrimaryRightOfUseOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryRightOfUseOverrideViews.toPrimaryRightOfUseOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
