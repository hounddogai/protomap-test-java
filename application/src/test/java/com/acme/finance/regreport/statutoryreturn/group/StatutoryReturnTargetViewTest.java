package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("code-642", "title-587");
        StatutoryReturnTargetView view = StatutoryReturnTargetViews.toStatutoryReturnTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnTargetViews.toStatutoryReturnTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
