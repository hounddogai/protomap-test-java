package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalContractSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("code-633", "label-596");
        SeasonalContractSegmentView view = SeasonalContractSegmentViews.toSeasonalContractSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalContractSegmentViews.toSeasonalContractSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
