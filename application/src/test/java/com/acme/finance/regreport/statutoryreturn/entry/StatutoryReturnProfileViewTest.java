package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("code-917", "name-204");
        StatutoryReturnProfileView view = StatutoryReturnProfileViews.toStatutoryReturnProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnProfileViews.toStatutoryReturnProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
