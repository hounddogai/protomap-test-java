package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionRequest item = ProvisionRequests.newProvisionRequest("code-279", "label-808");
        ProvisionRequestView view = ProvisionRequestViews.toProvisionRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionRequestViews.toProvisionRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
