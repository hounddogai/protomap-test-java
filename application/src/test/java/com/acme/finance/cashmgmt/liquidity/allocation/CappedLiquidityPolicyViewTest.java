package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedLiquidityPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("code-42", "label-686");
        CappedLiquidityPolicyView view = CappedLiquidityPolicyViews.toCappedLiquidityPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedLiquidityPolicyViews.toCappedLiquidityPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
