package com.acme.finance.taxops.provision.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalProvisionWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("code-442", "name-114");
        GlobalProvisionWindowView view = GlobalProvisionWindowViews.toGlobalProvisionWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalProvisionWindowViews.toGlobalProvisionWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
