package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionWindowRules {
    private ProvisionWindowRules() {}

    public static ProvisionWindowValidator defaultProvisionWindowValidator() {
        return new ProvisionWindowValidator(
                new ArrayList<>(List.of(
                        new ProvisionWindowCurrencyLengthRule(120),
                        new ProvisionWindowRequiredCodeRule("provision window needs a value"),
                        new ProvisionWindowCodeLengthRule(32))));
    }
}
