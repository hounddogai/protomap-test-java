package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictFilingVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictFilingVariance item = StrictFilingVariances.newStrictFilingVariance("code-460", "name-154");
        StrictFilingVarianceView view = StrictFilingVarianceViews.toStrictFilingVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictFilingVarianceViews.toStrictFilingVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
