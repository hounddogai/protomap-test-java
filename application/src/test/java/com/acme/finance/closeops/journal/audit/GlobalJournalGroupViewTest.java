package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalJournalGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalJournalGroup item = GlobalJournalGroups.newGlobalJournalGroup("code-437", "name-974");
        GlobalJournalGroupView view = GlobalJournalGroupViews.toGlobalJournalGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalJournalGroupViews.toGlobalJournalGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
