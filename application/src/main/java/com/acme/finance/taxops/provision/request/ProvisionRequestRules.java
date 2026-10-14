package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionRequestRules {
    private ProvisionRequestRules() {}

    public static ProvisionRequestValidator defaultProvisionRequestValidator() {
        return new ProvisionRequestValidator(
                new ArrayList<>(List.of(
                        new ProvisionRequestDescriptionLengthRule(255),
                        new ProvisionRequestRequiredDescriptionRule("provision request needs a value"),
                        new ProvisionRequestAllowedCodeRule(new ArrayList<>(List.of("fallback", "batched"))),
                        new ProvisionRequestCodeLengthRule(255))));
    }
}
