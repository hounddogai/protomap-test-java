package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingAgreement item = WithholdingAgreements.newWithholdingAgreement("code-414", "name-330");
        WithholdingAgreementView view = WithholdingAgreementViews.toWithholdingAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingAgreementViews.toWithholdingAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
