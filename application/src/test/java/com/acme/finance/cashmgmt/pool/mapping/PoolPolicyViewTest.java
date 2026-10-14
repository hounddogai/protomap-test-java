package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolPolicy item = PoolPolicies.newPoolPolicy("code-427", "title-413");
        PoolPolicyView view = PoolPolicyViews.toPoolPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolPolicyViews.toPoolPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
