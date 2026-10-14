package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedVarianceItemViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("code-761", "name-310");
        CappedVarianceItemView view = CappedVarianceItemViews.toCappedVarianceItemView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedVarianceItemViews.toCappedVarianceItemViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
