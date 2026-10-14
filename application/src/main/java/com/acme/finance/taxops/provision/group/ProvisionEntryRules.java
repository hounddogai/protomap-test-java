package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionEntryRules {
    private ProvisionEntryRules() {}

    public static ProvisionEntryValidator defaultProvisionEntryValidator() {
        return new ProvisionEntryValidator(
                new ArrayList<>(List.of(
                        new ProvisionEntryRequiredTitleRule("provision entry needs an entry"),
                        new ProvisionEntryRequiredCategoryRule("provision entry needs a value"),
                        new ProvisionEntryPinnedGuardRule(5.6))));
    }
}
