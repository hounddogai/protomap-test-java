package com.acme.finance.spendctl.purchasecard.preference;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardEntryRules {
    private PurchaseCardEntryRules() {}

    public static PurchaseCardEntryValidator defaultPurchaseCardEntryValidator() {
        return new PurchaseCardEntryValidator(
                new ArrayList<>(List.of(
                        new PurchaseCardEntryTitleLengthRule(86400),
                        new PurchaseCardEntryPinnedGuardRule(120),
                        new PurchaseCardEntryRequiredCodeRule("purchase card entry needs a value"),
                        new PurchaseCardEntryRegionLengthRule(80),
                        new PurchaseCardEntryRequiredInvoiceRefRule("purchase card entry needs an entry"))));
    }
}
