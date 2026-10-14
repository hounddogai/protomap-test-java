package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingCreditLineBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingCreditLineBatch item = RollingCreditLineBatches.newRollingCreditLineBatch("code-121", "label-804");
        RollingCreditLineBatchView view = RollingCreditLineBatchViews.toRollingCreditLineBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingCreditLineBatchViews.toRollingCreditLineBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
