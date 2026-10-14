package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingTaxReturnGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingTaxReturnGroup item = RollingTaxReturnGroups.newRollingTaxReturnGroup("code-986", "label-453");
        RollingTaxReturnGroupView view = RollingTaxReturnGroupViews.toRollingTaxReturnGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingTaxReturnGroupViews.toRollingTaxReturnGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
