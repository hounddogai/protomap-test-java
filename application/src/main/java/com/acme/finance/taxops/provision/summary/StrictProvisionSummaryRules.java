package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public final class StrictProvisionSummaryRules {
    private StrictProvisionSummaryRules() {}

    public static StrictProvisionSummaryValidator defaultStrictProvisionSummaryValidator() {
        return new StrictProvisionSummaryValidator(
                new ArrayList<>(List.of(
                        new StrictProvisionSummaryUpdatedAtRangeRule(80, 1000),
                        new StrictProvisionSummaryCreatedAtRangeRule(32, 120),
                        new StrictProvisionSummaryNameLengthRule(255))));
    }
}
