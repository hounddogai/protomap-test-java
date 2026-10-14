package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public final class CovenantManifestRules {
    private CovenantManifestRules() {}

    public static CovenantManifestValidator defaultCovenantManifestValidator() {
        return new CovenantManifestValidator(
                new ArrayList<>(List.of(
                        new CovenantManifestBudgetRangeRule(5.0, 304.5),
                        new CovenantManifestBatchSizeRangeRule(64, 3600),
                        new CovenantManifestCodePrefixRule("X"),
                        new CovenantManifestMaximumRangeRule(7.2, 3570.0),
                        new CovenantManifestCodeLengthRule(120),
                        new CovenantManifestNameLengthRule(86400))));
    }
}
