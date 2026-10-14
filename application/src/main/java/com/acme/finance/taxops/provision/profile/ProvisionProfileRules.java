package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionProfileRules {
    private ProvisionProfileRules() {}

    public static ProvisionProfileValidator defaultProvisionProfileValidator() {
        return new ProvisionProfileValidator(
                new ArrayList<>(List.of(
                        new ProvisionProfileApprovalLimitRangeRule(8.4, 2660.8),
                        new ProvisionProfileRequiredNotesRule("provision profile needs a value"),
                        new ProvisionProfileAllowedCodeRule(new ArrayList<>(List.of("adaptive", "regional"))),
                        new ProvisionProfileNotesLengthRule(32),
                        new ProvisionProfileRequiredLabelRule("provision profile needs an entry"),
                        new ProvisionProfileRequiredCodeRule("provision profile needs an entry"))));
    }
}
