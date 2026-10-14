package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractSegment item = ContractSegments.newContractSegment("code-805", "label-148");
        ContractSegmentView view = ContractSegmentViews.toContractSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractSegmentViews.toContractSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
