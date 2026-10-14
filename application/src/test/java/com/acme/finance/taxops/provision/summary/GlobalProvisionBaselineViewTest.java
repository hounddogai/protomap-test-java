package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalProvisionBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalProvisionBaseline item = GlobalProvisionBaselines.newGlobalProvisionBaseline("code-249", "title-466");
        GlobalProvisionBaselineView view = GlobalProvisionBaselineViews.toGlobalProvisionBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalProvisionBaselineViews.toGlobalProvisionBaselineViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
