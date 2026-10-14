package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public final class RenewalCheckpointRules {
    private RenewalCheckpointRules() {}

    public static RenewalCheckpointValidator defaultRenewalCheckpointValidator() {
        return new RenewalCheckpointValidator(
                new ArrayList<>(List.of(
                        new RenewalCheckpointRequiredLabelRule("renewal checkpoint needs a value"),
                        new RenewalCheckpointRequiredChecksumRule("renewal checkpoint needs a value"),
                        new RenewalCheckpointAllowedCodeRule(new ArrayList<>()))));
    }
}
