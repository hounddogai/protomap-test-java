package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryDriverOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryDriverOverride item = PrimaryDriverOverrides.newPrimaryDriverOverride("code-961", "label-102");
        PrimaryDriverOverrideView view = PrimaryDriverOverrideViews.toPrimaryDriverOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryDriverOverrideViews.toPrimaryDriverOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
