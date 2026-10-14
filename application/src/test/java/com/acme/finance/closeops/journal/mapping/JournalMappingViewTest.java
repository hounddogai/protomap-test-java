package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class JournalMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        JournalMapping item = JournalMappings.newJournalMapping("code-491", "title-277");
        JournalMappingView view = JournalMappingViews.toJournalMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, JournalMappingViews.toJournalMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
