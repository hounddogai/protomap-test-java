package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultTaxLotGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("code-581", "label-204");
        DefaultTaxLotGroupView view = DefaultTaxLotGroupViews.toDefaultTaxLotGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultTaxLotGroupViews.toDefaultTaxLotGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
