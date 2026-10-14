package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public final class RollingNexusRequestRules {
    private RollingNexusRequestRules() {}

    public static RollingNexusRequestValidator defaultRollingNexusRequestValidator() {
        return new RollingNexusRequestValidator(
                new ArrayList<>(List.of(
                        new RollingNexusRequestBookingDateRangeRule(64, 80),
                        new RollingNexusRequestRequiredGlAccountRule("rolling nexus request needs an entry"),
                        new RollingNexusRequestCodeLengthRule(255),
                        new RollingNexusRequestTitleLengthRule(255),
                        new RollingNexusRequestAllowedCodeRule(new ArrayList<>()))));
    }
}
