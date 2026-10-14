package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class EliminationCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("code-640", "title-63");
        EliminationCheckpointView view = EliminationCheckpointViews.toEliminationCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, EliminationCheckpointViews.toEliminationCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
