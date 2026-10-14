package com.acme.finance.closeops.consolidation.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledConsolidationAllocationRules {
    private ScheduledConsolidationAllocationRules() {}

    public static ScheduledConsolidationAllocationValidator defaultScheduledConsolidationAllocationValidator() {
        return new ScheduledConsolidationAllocationValidator(
                new ArrayList<>(List.of(
                        new ScheduledConsolidationAllocationCodeLengthRule(80),
                        new ScheduledConsolidationAllocationMaximumRangeRule(2.6, 4225.1),
                        new ScheduledConsolidationAllocationRequiredChecksumRule(
                                "scheduled consolidation allocation needs a value"),
                        new ScheduledConsolidationAllocationAllowedChecksumRule(new ArrayList<>(List.of("lenient", "legacy"))),
                        new ScheduledConsolidationAllocationChecksumLengthRule(255),
                        new ScheduledConsolidationAllocationOwnerIdLengthRule(16))));
    }
}
