package com.acme.finance.fpna.allocation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("code-13", "name-303");
        AllocationAgreementView view = AllocationAgreementViews.toAllocationAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationAgreementViews.toAllocationAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
