package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalNexusDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("code-822", "title-890");
        GlobalNexusDigestView view = GlobalNexusDigestViews.toGlobalNexusDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalNexusDigestViews.toGlobalNexusDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
