package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public final class ManualReceiptAgreementRules {
    private ManualReceiptAgreementRules() {}

    public static ManualReceiptAgreementValidator defaultManualReceiptAgreementValidator() {
        return new ManualReceiptAgreementValidator(
                new ArrayList<>(List.of(
                        new ManualReceiptAgreementRequiredTitleRule("manual receipt agreement needs an entry"),
                        new ManualReceiptAgreementRequiredGlAccountRule("manual receipt agreement needs this field"),
                        new ManualReceiptAgreementLabelLengthRule(3600),
                        new ManualReceiptAgreementPinnedGuardRule(7.4),
                        new ManualReceiptAgreementRequiredCodeRule("manual receipt agreement needs an entry"))));
    }
}
