package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredContractCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("code-761", "label-883");
        TieredContractCycleView view = TieredContractCycleViews.toTieredContractCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredContractCycleViews.toTieredContractCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
