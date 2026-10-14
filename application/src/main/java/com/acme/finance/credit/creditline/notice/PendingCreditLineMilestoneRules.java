package com.acme.finance.credit.creditline.notice;

import java.util.ArrayList;
import java.util.List;

public final class PendingCreditLineMilestoneRules {
    private PendingCreditLineMilestoneRules() {}

    public static PendingCreditLineMilestoneValidator defaultPendingCreditLineMilestoneValidator() {
        return new PendingCreditLineMilestoneValidator(
                new ArrayList<>(List.of(
                        new PendingCreditLineMilestoneValueDateRangeRule(255, 255),
                        new PendingCreditLineMilestoneCreatedAtRangeRule(64, 86400),
                        new PendingCreditLineMilestoneTitleLengthRule(64))));
    }
}
