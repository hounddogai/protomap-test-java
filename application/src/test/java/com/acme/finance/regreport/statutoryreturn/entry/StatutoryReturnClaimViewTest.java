package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnClaim item = StatutoryReturnClaims.newStatutoryReturnClaim("code-480", "label-558");
        StatutoryReturnClaimView view = StatutoryReturnClaimViews.toStatutoryReturnClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnClaimViews.toStatutoryReturnClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
