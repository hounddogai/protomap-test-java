package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalWithholdingCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalWithholdingCheckpoint item = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint("code-113", "title-897");
        GlobalWithholdingCheckpointView view = GlobalWithholdingCheckpointViews.toGlobalWithholdingCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalWithholdingCheckpointViews.toGlobalWithholdingCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
