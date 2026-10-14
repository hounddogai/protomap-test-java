package com.acme.finance.taxops.nexus.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusWindow item = NexusWindows.newNexusWindow("code-395", "title-336");
        NexusWindowView view = NexusWindowViews.toNexusWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusWindowViews.toNexusWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
