package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantVariance item = CovenantVariances.newCovenantVariance("code-706", "title-307");
        CovenantVarianceView view = CovenantVarianceViews.toCovenantVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantVarianceViews.toCovenantVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
