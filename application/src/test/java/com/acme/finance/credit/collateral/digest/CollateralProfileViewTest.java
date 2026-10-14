package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CollateralProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CollateralProfile item = CollateralProfiles.newCollateralProfile("code-947", "label-739");
        CollateralProfileView view = CollateralProfileViews.toCollateralProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CollateralProfileViews.toCollateralProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
