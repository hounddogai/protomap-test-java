package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultJournalBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("code-206", "title-48");
        DefaultJournalBundleView view = DefaultJournalBundleViews.toDefaultJournalBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultJournalBundleViews.toDefaultJournalBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
