package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolRequest item = PoolRequests.newPoolRequest("code-661", "label-181");
        PoolRequestView view = PoolRequestViews.toPoolRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolRequestViews.toPoolRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
