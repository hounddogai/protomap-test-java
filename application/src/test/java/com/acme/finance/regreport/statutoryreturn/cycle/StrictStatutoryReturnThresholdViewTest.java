package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictStatutoryReturnThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictStatutoryReturnThreshold item = StrictStatutoryReturnThresholds.newStrictStatutoryReturnThreshold("code-556", "title-740");
        StrictStatutoryReturnThresholdView view = StrictStatutoryReturnThresholdViews.toStrictStatutoryReturnThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictStatutoryReturnThresholdViews.toStrictStatutoryReturnThresholdViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
