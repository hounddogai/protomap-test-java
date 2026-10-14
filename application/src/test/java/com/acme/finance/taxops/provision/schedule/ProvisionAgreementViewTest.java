package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("code-511", "name-777");
        ProvisionAgreementView view = ProvisionAgreementViews.toProvisionAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionAgreementViews.toProvisionAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
