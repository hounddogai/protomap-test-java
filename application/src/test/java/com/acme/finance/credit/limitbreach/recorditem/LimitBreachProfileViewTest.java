package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachProfile item = LimitBreachProfiles.newLimitBreachProfile("code-493", "name-345");
        LimitBreachProfileView view = LimitBreachProfileViews.toLimitBreachProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachProfileViews.toLimitBreachProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
