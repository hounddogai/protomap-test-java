package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public final class RegionalHeadcountPlanLedgerRules {
    private RegionalHeadcountPlanLedgerRules() {}

    public static RegionalHeadcountPlanLedgerValidator defaultRegionalHeadcountPlanLedgerValidator() {
        return new RegionalHeadcountPlanLedgerValidator(
                new ArrayList<>(List.of(
                        new RegionalHeadcountPlanLedgerRegionLengthRule(64),
                        new RegionalHeadcountPlanLedgerRevisionRangeRule(32, 1000),
                        new RegionalHeadcountPlanLedgerRequiredRegionRule("regional headcount plan ledger needs this field"),
                        new RegionalHeadcountPlanLedgerRequiredNameRule("regional headcount plan ledger needs an entry"),
                        new RegionalHeadcountPlanLedgerCodeLengthRule(32),
                        new RegionalHeadcountPlanLedgerMinimumRangeRule(1.4, 4588.3))));
    }
}
