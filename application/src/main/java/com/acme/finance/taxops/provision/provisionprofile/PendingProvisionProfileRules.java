package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public final class PendingProvisionProfileRules {
    private PendingProvisionProfileRules() {}

    public static PendingProvisionProfileValidator defaultPendingProvisionProfileValidator() {
        return new PendingProvisionProfileValidator(
                new ArrayList<>(List.of(
                        new PendingProvisionProfileRequiredTitleRule("pending provision profile needs an entry"),
                        new PendingProvisionProfileContactEmailLengthRule(255),
                        new PendingProvisionProfileTitleLengthRule(64))));
    }
}
