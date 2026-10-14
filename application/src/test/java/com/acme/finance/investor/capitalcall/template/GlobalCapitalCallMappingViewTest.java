package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalCapitalCallMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("code-723", "title-897");
        GlobalCapitalCallMappingView view = GlobalCapitalCallMappingViews.toGlobalCapitalCallMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalCapitalCallMappingViews.toGlobalCapitalCallMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
