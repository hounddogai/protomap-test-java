package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedProvisionWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("code-349", "title-132");
        CappedProvisionWindowView view = CappedProvisionWindowViews.toCappedProvisionWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedProvisionWindowViews.toCappedProvisionWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
