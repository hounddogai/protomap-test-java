package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public final class PendingHeadcountPlanLedgerRules {
    private PendingHeadcountPlanLedgerRules() {}

    public static PendingHeadcountPlanLedgerValidator defaultPendingHeadcountPlanLedgerValidator() {
        return new PendingHeadcountPlanLedgerValidator(
                new ArrayList<>(List.of(
                        new PendingHeadcountPlanLedgerContactEmailLengthRule(64),
                        new PendingHeadcountPlanLedgerTagsLimitRule(32, new ArrayList<>()),
                        new PendingHeadcountPlanLedgerStartsAtRangeRule(16, 1000),
                        new PendingHeadcountPlanLedgerTitleLengthRule(80),
                        new PendingHeadcountPlanLedgerAllowedTitleRule(
                                new ArrayList<>(List.of("global", "seasonal", "scheduled"))))));
    }
}
