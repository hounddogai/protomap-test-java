package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class BillingCheckpointRules {
    private BillingCheckpointRules() {}

    public static BillingCheckpointValidator defaultBillingCheckpointValidator() {
        return new BillingCheckpointValidator(
                new ArrayList<>(List.of(
                        new BillingCheckpointRequiredCodeRule("billing checkpoint needs this field"),
                        new BillingCheckpointEntityCodeLengthRule(80),
                        new BillingCheckpointAllowedLabelRule(new ArrayList<>(List.of("rolling", "strict"))))));
    }
}
