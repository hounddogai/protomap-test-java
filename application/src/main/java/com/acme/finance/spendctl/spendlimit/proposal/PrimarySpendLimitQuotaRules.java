package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public final class PrimarySpendLimitQuotaRules {
    private PrimarySpendLimitQuotaRules() {}

    public static PrimarySpendLimitQuotaValidator defaultPrimarySpendLimitQuotaValidator() {
        return new PrimarySpendLimitQuotaValidator(
                new ArrayList<>(List.of(
                        new PrimarySpendLimitQuotaOwnerIdLengthRule(16),
                        new PrimarySpendLimitQuotaCodeLengthRule(32),
                        new PrimarySpendLimitQuotaRequiredOwnerIdRule("primary spend limit quota needs this field"),
                        new PrimarySpendLimitQuotaNameLengthRule(86400),
                        new PrimarySpendLimitQuotaRequiredNameRule("primary spend limit quota needs an entry"))));
    }
}
