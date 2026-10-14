package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalAssignment item = JournalAssignments.newJournalAssignment("code-682", "title-659");
        JournalAssignmentView view = JournalAssignmentViews.toJournalAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalAssignmentViews.toJournalAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
