package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedSubmissionCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedSubmissionCycle item = WeightedSubmissionCycles.newWeightedSubmissionCycle("code-957", "title-279");
        WeightedSubmissionCycleView view = WeightedSubmissionCycleViews.toWeightedSubmissionCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedSubmissionCycleViews.toWeightedSubmissionCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
