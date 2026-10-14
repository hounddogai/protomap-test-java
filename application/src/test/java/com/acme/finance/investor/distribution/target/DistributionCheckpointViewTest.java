package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionCheckpoint item = DistributionCheckpoints.newDistributionCheckpoint("code-102", "label-436");
        DistributionCheckpointView view = DistributionCheckpointViews.toDistributionCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionCheckpointViews.toDistributionCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
