package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusRequest item = NexusRequests.newNexusRequest("code-927", "title-994");
        NexusRequestView view = NexusRequestViews.toNexusRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusRequestViews.toNexusRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
