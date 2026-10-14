package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackPoolPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("code-754", "title-60");
        FallbackPoolPolicyView view = FallbackPoolPolicyViews.toFallbackPoolPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackPoolPolicyViews.toFallbackPoolPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
