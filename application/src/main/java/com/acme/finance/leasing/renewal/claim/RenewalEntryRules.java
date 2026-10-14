package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public final class RenewalEntryRules {
    private RenewalEntryRules() {}

    public static RenewalEntryValidator defaultRenewalEntryValidator() {
        return new RenewalEntryValidator(
                new ArrayList<>(List.of(
                        new RenewalEntryLabelLengthRule(80),
                        new RenewalEntryRequiredLabelRule("renewal entry needs a value"),
                        new RenewalEntryCodePrefixRule("X"),
                        new RenewalEntryCodeLengthRule(1000))));
    }
}
