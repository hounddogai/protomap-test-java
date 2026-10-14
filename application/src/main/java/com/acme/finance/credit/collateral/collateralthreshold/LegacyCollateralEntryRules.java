package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public final class LegacyCollateralEntryRules {
    private LegacyCollateralEntryRules() {}

    public static LegacyCollateralEntryValidator defaultLegacyCollateralEntryValidator() {
        return new LegacyCollateralEntryValidator(
                new ArrayList<>(List.of(
                        new LegacyCollateralEntryArchivedGuardRule(16),
                        new LegacyCollateralEntryCapacityRangeRule(255, 3600),
                        new LegacyCollateralEntryLabelLengthRule(80),
                        new LegacyCollateralEntryPrincipalRangeRule(7.4, 329.8))));
    }
}
