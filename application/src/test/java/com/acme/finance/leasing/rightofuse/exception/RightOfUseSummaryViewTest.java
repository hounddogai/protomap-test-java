package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("code-32", "name-222");
        RightOfUseSummaryView view = RightOfUseSummaryViews.toRightOfUseSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseSummaryViews.toRightOfUseSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
