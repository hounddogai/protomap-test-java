package com.acme.finance.taxops.provision.digest;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionDigestRules {
    private ProvisionDigestRules() {}

    public static ProvisionDigestValidator defaultProvisionDigestValidator() {
        return new ProvisionDigestValidator(
                new ArrayList<>(List.of(
                        new ProvisionDigestRequiredNameRule("provision digest needs an entry"),
                        new ProvisionDigestRequiredEntityCodeRule("provision digest needs this field"),
                        new ProvisionDigestEntityCodeLengthRule(80),
                        new ProvisionDigestRequiredCodeRule("provision digest needs a value"),
                        new ProvisionDigestLimitRangeRule(16, 255),
                        new ProvisionDigestRequiredCategoryRule("provision digest needs an entry"))));
    }
}
