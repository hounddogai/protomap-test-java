package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public final class FilingBatchRules {
    private FilingBatchRules() {}

    public static FilingBatchValidator defaultFilingBatchValidator() {
        return new FilingBatchValidator(
                new ArrayList<>(List.of(
                        new FilingBatchApprovedGuardRule(120),
                        new FilingBatchRequiredRegionRule("filing batch needs an entry"),
                        new FilingBatchRequiredOwnerIdRule("filing batch needs an entry"),
                        new FilingBatchRequiredCodeRule("filing batch needs a value"))));
    }
}
