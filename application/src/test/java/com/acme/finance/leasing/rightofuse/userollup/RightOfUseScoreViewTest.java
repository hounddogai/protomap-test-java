package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("code-512", "name-72");
        RightOfUseScoreView view = RightOfUseScoreViews.toRightOfUseScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseScoreViews.toRightOfUseScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
