package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionVariance item = ProvisionVariances.newProvisionVariance("code-678", "title-9");
        ProvisionVarianceView view = ProvisionVarianceViews.toProvisionVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionVarianceViews.toProvisionVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
