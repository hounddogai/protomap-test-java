package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class NexusGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        NexusGroup item = NexusGroups.newNexusGroup("code-461", "label-629");
        NexusGroupView view = NexusGroupViews.toNexusGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, NexusGroupViews.toNexusGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
