package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnMapping item = StatutoryReturnMappings.newStatutoryReturnMapping("code-370", "label-777");
        StatutoryReturnMappingView view = StatutoryReturnMappingViews.toStatutoryReturnMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnMappingViews.toStatutoryReturnMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
