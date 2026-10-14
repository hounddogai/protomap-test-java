package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public final class CappedProvisionWindowRules {
    private CappedProvisionWindowRules() {}

    public static CappedProvisionWindowValidator defaultCappedProvisionWindowValidator() {
        return new CappedProvisionWindowValidator(
                new ArrayList<>(List.of(
                        new CappedProvisionWindowValueDateRangeRule(120, 3600),
                        new CappedProvisionWindowCodePrefixRule("X"),
                        new CappedProvisionWindowRequiredTitleRule("capped provision window needs a value"),
                        new CappedProvisionWindowRequiredCategoryRule("capped provision window needs a value"))));
    }
}
