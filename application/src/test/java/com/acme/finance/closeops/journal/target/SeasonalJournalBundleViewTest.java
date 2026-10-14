package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalJournalBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("code-212", "title-177");
        SeasonalJournalBundleView view = SeasonalJournalBundleViews.toSeasonalJournalBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalJournalBundleViews.toSeasonalJournalBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
