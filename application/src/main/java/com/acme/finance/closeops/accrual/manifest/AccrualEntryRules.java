package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AccrualEntryRules {
    private AccrualEntryRules() {}

    public static AccrualEntryValidator defaultAccrualEntryValidator() {
        return new AccrualEntryValidator(
                new ArrayList<>(List.of(
                        new AccrualEntryInvoiceRefLengthRule(64),
                        new AccrualEntryAllowedCodeRule(new ArrayList<>(List.of("batched", "scheduled", "default"))),
                        new AccrualEntryRequiredCodeRule("accrual entry needs an entry"),
                        new AccrualEntryCodeLengthRule(3600))));
    }
}
