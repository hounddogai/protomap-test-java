package com.acme.finance.investor.commitment.commitmenttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalCommitmentThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalCommitmentThreshold item = SeasonalCommitmentThresholds.newSeasonalCommitmentThreshold("code-246", "title-358");
        SeasonalCommitmentThresholdView view = SeasonalCommitmentThresholdViews.toSeasonalCommitmentThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalCommitmentThresholdViews.toSeasonalCommitmentThresholdViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
