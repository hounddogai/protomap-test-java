package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePricePolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("code-244", "name-643");
        StandalonePricePolicyView view = StandalonePricePolicyViews.toStandalonePricePolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePricePolicyViews.toStandalonePricePolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
