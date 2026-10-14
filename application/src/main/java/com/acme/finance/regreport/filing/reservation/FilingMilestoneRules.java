package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;
import java.util.List;

public final class FilingMilestoneRules {
    private FilingMilestoneRules() {}

    public static FilingMilestoneValidator defaultFilingMilestoneValidator() {
        return new FilingMilestoneValidator(
                new ArrayList<>(List.of(
                        new FilingMilestoneQuantityRangeRule(120, 120),
                        new FilingMilestoneTimezoneLengthRule(1000),
                        new FilingMilestoneAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new FilingMilestoneReviewerLengthRule(32),
                        new FilingMilestonePrincipalRangeRule(4.1, 1641.4))));
    }
}
