package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalSubmissionTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalSubmissionTier item = RegionalSubmissionTiers.newRegionalSubmissionTier("code-886", "title-808");
        RegionalSubmissionTierView view = RegionalSubmissionTierViews.toRegionalSubmissionTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalSubmissionTierViews.toRegionalSubmissionTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
