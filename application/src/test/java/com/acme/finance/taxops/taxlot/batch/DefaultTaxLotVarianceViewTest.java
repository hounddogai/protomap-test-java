package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultTaxLotVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultTaxLotVariance item = DefaultTaxLotVariances.newDefaultTaxLotVariance("code-227", "label-515");
        DefaultTaxLotVarianceView view = DefaultTaxLotVarianceViews.toDefaultTaxLotVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultTaxLotVarianceViews.toDefaultTaxLotVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
