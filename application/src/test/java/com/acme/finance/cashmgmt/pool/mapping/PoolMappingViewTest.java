package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolMapping item = PoolMappings.newPoolMapping("code-213", "label-524");
        PoolMappingView view = PoolMappingViews.toPoolMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolMappingViews.toPoolMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
