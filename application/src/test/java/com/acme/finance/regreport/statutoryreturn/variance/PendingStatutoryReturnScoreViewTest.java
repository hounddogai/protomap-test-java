package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingStatutoryReturnScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingStatutoryReturnScore item = PendingStatutoryReturnScores.newPendingStatutoryReturnScore("code-181", "name-291");
        PendingStatutoryReturnScoreView view = PendingStatutoryReturnScoreViews.toPendingStatutoryReturnScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingStatutoryReturnScoreViews.toPendingStatutoryReturnScoreViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
