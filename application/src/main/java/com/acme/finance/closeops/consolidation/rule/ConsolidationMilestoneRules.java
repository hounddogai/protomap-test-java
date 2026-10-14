package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationMilestoneRules {
    private ConsolidationMilestoneRules() {}

    public static ConsolidationMilestoneValidator defaultConsolidationMilestoneValidator() {
        return new ConsolidationMilestoneValidator(
                new ArrayList<>(List.of(
                        new ConsolidationMilestoneRequiredLabelRule("consolidation milestone needs this field"),
                        new ConsolidationMilestoneCodeLengthRule(3600),
                        new ConsolidationMilestoneAllowedTimezoneRule(new ArrayList<>()),
                        new ConsolidationMilestoneValueDateRangeRule(16, 86400),
                        new ConsolidationMilestoneRequiredTimezoneRule("consolidation milestone needs this field"),
                        new ConsolidationMilestoneQuantityRangeRule(120, 120))));
    }
}
