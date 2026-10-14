package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingWindow item = BillingWindows.newBillingWindow("code-868", "title-624");
        BillingWindowView view = BillingWindowViews.toBillingWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingWindowViews.toBillingWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
