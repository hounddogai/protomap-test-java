package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveContractSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveContractSegment item = AdaptiveContractSegments.newAdaptiveContractSegment("code-91", "label-628");
        AdaptiveContractSegmentView view = AdaptiveContractSegmentViews.toAdaptiveContractSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveContractSegmentViews.toAdaptiveContractSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
