package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardAgreementRules {
    private PurchaseCardAgreementRules() {}

    public static PurchaseCardAgreementValidator defaultPurchaseCardAgreementValidator() {
        return new PurchaseCardAgreementValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardAgreementLabelLengthRule(16),
                        new PurchaseCardAgreementPinnedGuardRule(5.1),
                        new PurchaseCardAgreementDurationMinutesRangeRule(64, 80),
                        new PurchaseCardAgreementInvoiceRefLengthRule(32),
                        new PurchaseCardAgreementRequiredLabelRule("purchase card agreement needs this field"),
                        new PurchaseCardAgreementBatchSizeRangeRule(32, 64))));
    }
}
