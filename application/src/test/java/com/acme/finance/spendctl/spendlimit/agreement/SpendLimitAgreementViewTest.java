package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SpendLimitAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("code-216", "label-100");
        SpendLimitAgreementView view = SpendLimitAgreementViews.toSpendLimitAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SpendLimitAgreementViews.toSpendLimitAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
