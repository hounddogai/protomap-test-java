package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class ManualLimitBreachProposalRules {
    private ManualLimitBreachProposalRules() {}

    public static ManualLimitBreachProposalValidator defaultManualLimitBreachProposalValidator() {
        return new ManualLimitBreachProposalValidator(
                new ArrayList<>(List.of(
                        new ManualLimitBreachProposalAllowedGlAccountRule(new ArrayList<>(List.of("strict"))),
                        new ManualLimitBreachProposalVersionRangeRule(3600, 86400),
                        new ManualLimitBreachProposalGlAccountLengthRule(120),
                        new ManualLimitBreachProposalRequiredCostCenterRule("manual limit breach proposal needs this field"),
                        new ManualLimitBreachProposalAmountRangeRule(3.3, 508.5))));
    }
}
