package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingFilingVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingFilingVariance item = RollingFilingVariances.newRollingFilingVariance("code-288", "label-319");
        RollingFilingVarianceView view = RollingFilingVarianceViews.toRollingFilingVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingFilingVarianceViews.toRollingFilingVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
