package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalJournalGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("code-806", "label-438");
        RegionalJournalGroupView view = RegionalJournalGroupViews.toRegionalJournalGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalJournalGroupViews.toRegionalJournalGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
