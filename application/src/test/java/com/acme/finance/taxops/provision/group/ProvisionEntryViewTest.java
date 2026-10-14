package com.acme.finance.taxops.provision.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionEntry item = ProvisionEntries.newProvisionEntry("code-42", "title-624");
        ProvisionEntryView view = ProvisionEntryViews.toProvisionEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionEntryViews.toProvisionEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
