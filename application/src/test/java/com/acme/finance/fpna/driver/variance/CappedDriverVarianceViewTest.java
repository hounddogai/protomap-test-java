package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedDriverVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedDriverVariance item = CappedDriverVariances.newCappedDriverVariance("code-393", "label-773");
        CappedDriverVarianceView view = CappedDriverVarianceViews.toCappedDriverVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedDriverVarianceViews.toCappedDriverVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
