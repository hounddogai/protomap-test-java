package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public final class VarianceCycleRules {
    private VarianceCycleRules() {}

    public static VarianceCycleValidator defaultVarianceCycleValidator() {
        return new VarianceCycleValidator(
                new ArrayList<>(List.of(
                        new VarianceCycleCodeLengthRule(80),
                        new VarianceCycleRequiredExternalRefRule("variance cycle needs a value"),
                        new VarianceCycleCodePrefixRule("REF"),
                        new VarianceCycleRequiredCodeRule("variance cycle needs this field"),
                        new VarianceCycleTitleLengthRule(120))));
    }
}
