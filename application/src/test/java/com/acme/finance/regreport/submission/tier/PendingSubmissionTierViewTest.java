package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingSubmissionTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingSubmissionTier item = PendingSubmissionTiers.newPendingSubmissionTier("code-893", "title-432");
        PendingSubmissionTierView view = PendingSubmissionTierViews.toPendingSubmissionTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingSubmissionTierViews.toPendingSubmissionTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
