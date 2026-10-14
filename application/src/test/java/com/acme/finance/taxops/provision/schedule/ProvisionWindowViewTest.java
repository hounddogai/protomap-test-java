package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionWindow item = ProvisionWindows.newProvisionWindow("code-246", "title-796");
        ProvisionWindowView view = ProvisionWindowViews.toProvisionWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionWindowViews.toProvisionWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
