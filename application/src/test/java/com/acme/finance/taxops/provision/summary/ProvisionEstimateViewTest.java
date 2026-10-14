package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("code-803", "label-956");
        ProvisionEstimateView view = ProvisionEstimateViews.toProvisionEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionEstimateViews.toProvisionEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
