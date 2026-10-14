package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledBankStatementAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledBankStatementAgreement item = ScheduledBankStatementAgreements.newScheduledBankStatementAgreement("code-165", "label-52");
        ScheduledBankStatementAgreementView view = ScheduledBankStatementAgreementViews.toScheduledBankStatementAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledBankStatementAgreementViews.toScheduledBankStatementAgreementViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
