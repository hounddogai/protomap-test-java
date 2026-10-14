package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualFundMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualFundMapping item = ManualFundMappings.newManualFundMapping("code-517", "label-298");
        ManualFundMappingView view = ManualFundMappingViews.toManualFundMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualFundMappingViews.toManualFundMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
