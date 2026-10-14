package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineMetric item = CreditLineMetrics.newCreditLineMetric("code-651", "label-400");
        CreditLineMetricView view = CreditLineMetricViews.toCreditLineMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineMetricViews.toCreditLineMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
