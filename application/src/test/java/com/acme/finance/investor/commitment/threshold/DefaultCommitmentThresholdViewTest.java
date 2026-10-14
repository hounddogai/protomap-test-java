package com.acme.finance.investor.commitment.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultCommitmentThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultCommitmentThreshold item = DefaultCommitmentThresholds.newDefaultCommitmentThreshold("code-955", "title-695");
        DefaultCommitmentThresholdView view = DefaultCommitmentThresholdViews.toDefaultCommitmentThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultCommitmentThresholdViews.toDefaultCommitmentThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
