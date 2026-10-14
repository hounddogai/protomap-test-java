package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationDigest item = EliminationDigests.newEliminationDigest("code-952", "name-883");
        EliminationDigestView view = EliminationDigestViews.toEliminationDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationDigestViews.toEliminationDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
