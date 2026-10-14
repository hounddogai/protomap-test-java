package com.acme.finance.taxops.provision.exception;

import java.util.ArrayList;
import java.util.List;

public final class TieredProvisionProfileRules {
    private TieredProvisionProfileRules() {}

    public static TieredProvisionProfileValidator defaultTieredProvisionProfileValidator() {
        return new TieredProvisionProfileValidator(
                new ArrayList<>(List.of(
                        new TieredProvisionProfileAllowedUnitRule(new ArrayList<>(List.of("pending", "capped"))),
                        new TieredProvisionProfilePhoneLengthRule(16),
                        new TieredProvisionProfileLabelLengthRule(86400),
                        new TieredProvisionProfileFxRateRangeRule(5.6, 3551.4),
                        new TieredProvisionProfileAttemptsRangeRule(64, 86400),
                        new TieredProvisionProfileRequiredLabelRule("tiered provision profile needs an entry"))));
    }
}
