package com.acme.finance.credit.covenant.milestone;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCovenantAssignmentRules {
    private FallbackCovenantAssignmentRules() {}

    public static FallbackCovenantAssignmentValidator defaultFallbackCovenantAssignmentValidator() {
        return new FallbackCovenantAssignmentValidator(
                new ArrayList<>(List.of(
                        new FallbackCovenantAssignmentRequiredLabelRule("fallback covenant assignment needs this field"),
                        new FallbackCovenantAssignmentRequiredRegionRule("fallback covenant assignment needs an entry"),
                        new FallbackCovenantAssignmentTagsLimitRule(16, new ArrayList<>(List.of("rolling", "capped", "strict"))))));
    }
}
