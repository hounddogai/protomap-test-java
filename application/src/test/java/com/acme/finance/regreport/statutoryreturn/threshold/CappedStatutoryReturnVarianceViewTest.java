package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedStatutoryReturnVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedStatutoryReturnVariance item = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance("code-701", "label-731");
        CappedStatutoryReturnVarianceView view = CappedStatutoryReturnVarianceViews.toCappedStatutoryReturnVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedStatutoryReturnVarianceViews.toCappedStatutoryReturnVarianceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
