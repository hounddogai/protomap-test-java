package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationGroup item = EliminationGroups.newEliminationGroup("code-92", "label-341");
        EliminationGroupView view = EliminationGroupViews.toEliminationGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationGroupViews.toEliminationGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
