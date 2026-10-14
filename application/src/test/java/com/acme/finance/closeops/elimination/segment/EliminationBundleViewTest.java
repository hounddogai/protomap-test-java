package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationBundle item = EliminationBundles.newEliminationBundle("code-572", "title-380");
        EliminationBundleView view = EliminationBundleViews.toEliminationBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationBundleViews.toEliminationBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
