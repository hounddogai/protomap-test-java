package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryContractCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("code-213", "title-370");
        PrimaryContractCycleView view = PrimaryContractCycleViews.toPrimaryContractCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryContractCycleViews.toPrimaryContractCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
