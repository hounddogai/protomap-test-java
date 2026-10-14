package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredRenewalGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("code-185", "title-414");
        TieredRenewalGroupView view = TieredRenewalGroupViews.toTieredRenewalGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredRenewalGroupViews.toTieredRenewalGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
