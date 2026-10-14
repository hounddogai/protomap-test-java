package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RenewalGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RenewalGroup item = RenewalGroups.newRenewalGroup("code-230", "title-10");
        RenewalGroupView view = RenewalGroupViews.toRenewalGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RenewalGroupViews.toRenewalGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
