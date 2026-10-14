package com.acme.finance.taxops.provision.provisionsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultProvisionPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("code-977", "name-508");
        DefaultProvisionPreferenceView view = DefaultProvisionPreferenceViews.toDefaultProvisionPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultProvisionPreferenceViews.toDefaultProvisionPreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
