package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalSubmissionCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalSubmissionCycle item = GlobalSubmissionCycles.newGlobalSubmissionCycle("code-868", "label-681");
        GlobalSubmissionCycleView view = GlobalSubmissionCycleViews.toGlobalSubmissionCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalSubmissionCycleViews.toGlobalSubmissionCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
