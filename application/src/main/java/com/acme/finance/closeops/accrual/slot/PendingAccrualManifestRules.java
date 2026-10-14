package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public final class PendingAccrualManifestRules {
    private PendingAccrualManifestRules() {}

    public static PendingAccrualManifestValidator defaultPendingAccrualManifestValidator() {
        return new PendingAccrualManifestValidator(
                new ArrayList<>(List.of(
                        new PendingAccrualManifestMinimumRangeRule(4.4, 2700.6),
                        new PendingAccrualManifestCodePrefixRule("X"),
                        new PendingAccrualManifestTaxRateRangeRule(4.1, 952.7),
                        new PendingAccrualManifestExposureRangeRule(7.2, 2279.7),
                        new PendingAccrualManifestRequiredNameRule("pending accrual manifest needs a value"),
                        new PendingAccrualManifestMarginRangeRule(7.3, 2597.5))));
    }
}
