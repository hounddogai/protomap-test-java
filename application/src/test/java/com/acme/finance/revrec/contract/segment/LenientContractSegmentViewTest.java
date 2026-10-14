package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientContractSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("code-576", "title-653");
        LenientContractSegmentView view = LenientContractSegmentViews.toLenientContractSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientContractSegmentViews.toLenientContractSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
