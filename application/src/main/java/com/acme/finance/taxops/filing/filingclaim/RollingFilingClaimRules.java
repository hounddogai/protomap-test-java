package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;

public final class RollingFilingClaimRules {
    private RollingFilingClaimRules() {}

    public static RollingFilingClaimValidator defaultRollingFilingClaimValidator() {
        return new RollingFilingClaimValidator(
                new ArrayList<>(List.of(
                        new RollingFilingClaimCostCenterLengthRule(64),
                        new RollingFilingClaimRequiredCostCenterRule("rolling filing claim needs a value"),
                        new RollingFilingClaimRequiredLabelRule("rolling filing claim needs this field"))));
    }
}
