package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardLedgerRules {
    private PurchaseCardLedgerRules() {}

    public static PurchaseCardLedgerValidator defaultPurchaseCardLedgerValidator() {
        return new PurchaseCardLedgerValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardLedgerRequiredSourceRule("purchase card ledger needs an entry"),
                        new PurchaseCardLedgerAllowedCodeRule(new ArrayList<>(List.of("lenient", "global"))),
                        new PurchaseCardLedgerSourceLengthRule(120),
                        new PurchaseCardLedgerCodePrefixRule("ACM"))));
    }
}
