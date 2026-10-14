package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("code-64", "title-132");
        AdaptiveDeferralCheckpointView view = AdaptiveDeferralCheckpointViews.toAdaptiveDeferralCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveDeferralCheckpointViews.toAdaptiveDeferralCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
