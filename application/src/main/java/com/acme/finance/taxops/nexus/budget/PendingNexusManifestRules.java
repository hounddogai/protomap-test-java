package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public final class PendingNexusManifestRules {
    private PendingNexusManifestRules() {}

    public static PendingNexusManifestValidator defaultPendingNexusManifestValidator() {
        return new PendingNexusManifestValidator(
                new ArrayList<>(List.of(
                        new PendingNexusManifestGraceDaysRangeRule(32, 32),
                        new PendingNexusManifestBookingDateRangeRule(120, 86400),
                        new PendingNexusManifestCodePrefixRule("Q"),
                        new PendingNexusManifestAttemptsRangeRule(32, 86400),
                        new PendingNexusManifestRequiredLocaleRule("pending nexus manifest needs an entry"),
                        new PendingNexusManifestTenorDaysRangeRule(16, 255))));
    }
}
