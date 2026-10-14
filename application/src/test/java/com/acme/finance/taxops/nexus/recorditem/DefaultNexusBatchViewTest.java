package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultNexusBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("code-603", "label-643");
        DefaultNexusBatchView view = DefaultNexusBatchViews.toDefaultNexusBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultNexusBatchViews.toDefaultNexusBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
