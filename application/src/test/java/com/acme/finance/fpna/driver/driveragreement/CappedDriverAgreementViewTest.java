package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedDriverAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("code-156", "title-24");
        CappedDriverAgreementView view = CappedDriverAgreementViews.toCappedDriverAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedDriverAgreementViews.toCappedDriverAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
