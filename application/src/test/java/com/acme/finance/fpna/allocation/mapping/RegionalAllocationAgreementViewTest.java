package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalAllocationAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("code-727", "label-207");
        RegionalAllocationAgreementView view = RegionalAllocationAgreementViews.toRegionalAllocationAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalAllocationAgreementViews.toRegionalAllocationAgreementViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
