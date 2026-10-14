package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantMapping item = CovenantMappings.newCovenantMapping("code-402", "title-633");
        CovenantMappingView view = CovenantMappingViews.toCovenantMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantMappingViews.toCovenantMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
