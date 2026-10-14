package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingProvisionAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("code-883", "name-690");
        RollingProvisionAgreementView view = RollingProvisionAgreementViews.toRollingProvisionAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingProvisionAgreementViews.toRollingProvisionAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
