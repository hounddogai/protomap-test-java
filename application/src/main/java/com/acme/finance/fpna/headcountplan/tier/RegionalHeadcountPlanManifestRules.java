package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;

public final class RegionalHeadcountPlanManifestRules {
    private RegionalHeadcountPlanManifestRules() {}

    public static RegionalHeadcountPlanManifestValidator defaultRegionalHeadcountPlanManifestValidator() {
        return new RegionalHeadcountPlanManifestValidator(
                new ArrayList<>(List.of(
                        new RegionalHeadcountPlanManifestCodeLengthRule(80),
                        new RegionalHeadcountPlanManifestRequiredTitleRule("regional headcount plan manifest needs a value"),
                        new RegionalHeadcountPlanManifestScoreRangeRule(9.0, 1694.3),
                        new RegionalHeadcountPlanManifestCodePrefixRule("OPS"))));
    }
}
