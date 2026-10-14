package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictTaxReturnOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("code-762", "label-823");
        StrictTaxReturnOverrideView view = StrictTaxReturnOverrideViews.toStrictTaxReturnOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictTaxReturnOverrideViews.toStrictTaxReturnOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
