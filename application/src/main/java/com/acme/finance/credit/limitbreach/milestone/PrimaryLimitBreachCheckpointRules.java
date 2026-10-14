package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryLimitBreachCheckpointRules {
    private PrimaryLimitBreachCheckpointRules() {}

    public static PrimaryLimitBreachCheckpointValidator defaultPrimaryLimitBreachCheckpointValidator() {
        return new PrimaryLimitBreachCheckpointValidator(
                new ArrayList<>(List.of(
                        new PrimaryLimitBreachCheckpointAllowedCodeRule(new ArrayList<>(List.of("pending", "manual"))),
                        new PrimaryLimitBreachCheckpointGraceDaysRangeRule(16, 3600),
                        new PrimaryLimitBreachCheckpointRequiredCodeRule("primary limit breach checkpoint needs an entry"),
                        new PrimaryLimitBreachCheckpointTaxRateRangeRule(2.1, 201.1),
                        new PrimaryLimitBreachCheckpointLabelLengthRule(64))));
    }
}
