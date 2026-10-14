package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveDistributionCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveDistributionCheckpoint item = AdaptiveDistributionCheckpoints.newAdaptiveDistributionCheckpoint("code-679", "title-471");
        AdaptiveDistributionCheckpointView view = AdaptiveDistributionCheckpointViews.toAdaptiveDistributionCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveDistributionCheckpointViews.toAdaptiveDistributionCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
