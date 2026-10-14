package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryPolicyBreachLedgerRules {
    private PrimaryPolicyBreachLedgerRules() {}

    public static PrimaryPolicyBreachLedgerValidator defaultPrimaryPolicyBreachLedgerValidator() {
        return new PrimaryPolicyBreachLedgerValidator(
                new ArrayList<>(List.of(
                        new PrimaryPolicyBreachLedgerArchivedGuardRule(7.5),
                        new PrimaryPolicyBreachLedgerRequiredTitleRule("primary policy breach ledger needs an entry"),
                        new PrimaryPolicyBreachLedgerTitleLengthRule(16),
                        new PrimaryPolicyBreachLedgerSourceLengthRule(120),
                        new PrimaryPolicyBreachLedgerRetriesRangeRule(3600, 3600),
                        new PrimaryPolicyBreachLedgerRequiredSourceRule("primary policy breach ledger needs this field"))));
    }
}
