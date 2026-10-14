package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public final class VarianceOverrideRules {
    private VarianceOverrideRules() {}

    public static VarianceOverrideValidator defaultVarianceOverrideValidator() {
        return new VarianceOverrideValidator(
                new ArrayList<>(List.of(
                        new VarianceOverrideTitleLengthRule(1000),
                        new VarianceOverrideRequiredGlAccountRule("variance override needs this field"),
                        new VarianceOverrideRequiredLabelRule("variance override needs a value"),
                        new VarianceOverrideAllowedCodeRule(new ArrayList<>(List.of("batched", "manual"))),
                        new VarianceOverrideCodeLengthRule(64))));
    }
}
