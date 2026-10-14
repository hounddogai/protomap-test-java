package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalContractSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("code-748", "label-27");
        GlobalContractSummaryView view = GlobalContractSummaryViews.toGlobalContractSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalContractSummaryViews.toGlobalContractSummaryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
