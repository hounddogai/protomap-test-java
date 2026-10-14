package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusEntry item = NexusEntries.newNexusEntry("code-801", "label-55");
        NexusEntryView view = NexusEntryViews.toNexusEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusEntryViews.toNexusEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
