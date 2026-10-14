package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalAllocation item = JournalAllocations.newJournalAllocation("code-780", "name-319");
        JournalAllocationView view = JournalAllocationViews.toJournalAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalAllocationViews.toJournalAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
