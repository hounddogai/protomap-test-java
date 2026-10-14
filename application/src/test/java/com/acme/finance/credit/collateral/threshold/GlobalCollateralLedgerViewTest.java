package com.acme.finance.credit.collateral.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalCollateralLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalCollateralLedger item = GlobalCollateralLedgers.newGlobalCollateralLedger("code-694", "name-472");
        GlobalCollateralLedgerView view = GlobalCollateralLedgerViews.toGlobalCollateralLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalCollateralLedgerViews.toGlobalCollateralLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
