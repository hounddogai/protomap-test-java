package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedLiquidityAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("code-504", "name-261");
        CappedLiquidityAgreementView view = CappedLiquidityAgreementViews.toCappedLiquidityAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedLiquidityAgreementViews.toCappedLiquidityAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
