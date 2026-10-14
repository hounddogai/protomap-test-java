package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingStandalonePriceGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingStandalonePriceGroup item = RollingStandalonePriceGroups.newRollingStandalonePriceGroup("code-803", "title-939");
        RollingStandalonePriceGroupView view = RollingStandalonePriceGroupViews.toRollingStandalonePriceGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingStandalonePriceGroupViews.toRollingStandalonePriceGroupViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
