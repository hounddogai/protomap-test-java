package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingProvisionPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("code-30", "title-92");
        RollingProvisionPreferenceView view = RollingProvisionPreferenceViews.toRollingProvisionPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingProvisionPreferenceViews.toRollingProvisionPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
