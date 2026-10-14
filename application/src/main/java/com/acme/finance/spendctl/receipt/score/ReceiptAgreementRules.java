package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptAgreementRules {
    private ReceiptAgreementRules() {}

    public static ReceiptAgreementValidator defaultReceiptAgreementValidator() {
        return new ReceiptAgreementValidator(
                new ArrayList<>(List.of(
                        new ReceiptAgreementRequiredRegionRule("receipt agreement needs an entry"),
                        new ReceiptAgreementArchivedGuardRule(5.9),
                        new ReceiptAgreementAllowedRegionRule(new ArrayList<>(List.of("default"))),
                        new ReceiptAgreementTaxRateRangeRule(4.6, 1688.2),
                        new ReceiptAgreementRequiredTitleRule("receipt agreement needs an entry"),
                        new ReceiptAgreementCodePrefixRule("OPS"))));
    }
}
