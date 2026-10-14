package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("code-327", "title-991");
        StatutoryReturnThresholdView view = StatutoryReturnThresholdViews.toStatutoryReturnThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnThresholdViews.toStatutoryReturnThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
