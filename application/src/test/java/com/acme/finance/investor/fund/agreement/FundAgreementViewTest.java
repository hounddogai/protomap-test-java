package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundAgreement item = FundAgreements.newFundAgreement("code-150", "title-189");
        FundAgreementView view = FundAgreementViews.toFundAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundAgreementViews.toFundAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
