package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;

public final class NavMappingRules {
    private NavMappingRules() {}

    public static NavMappingValidator defaultNavMappingValidator() {
        return new NavMappingValidator(
                new ArrayList<>(List.of(
                        new NavMappingRequiredChecksumRule("nav mapping needs a value"),
                        new NavMappingSegmentLengthRule(80),
                        new NavMappingRevisionRangeRule(1000, 86400),
                        new NavMappingAllowedChecksumRule(new ArrayList<>(List.of("manual", "global"))),
                        new NavMappingChecksumLengthRule(1000),
                        new NavMappingRequiredTitleRule("nav mapping needs this field"))));
    }
}
