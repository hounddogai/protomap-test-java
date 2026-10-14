package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedJournalAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedJournalAllocation item = CappedJournalAllocations.newCappedJournalAllocation("code-47", "name-631");
        CappedJournalAllocationView view = CappedJournalAllocationViews.toCappedJournalAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedJournalAllocationViews.toCappedJournalAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
