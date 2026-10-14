package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseMappingRules {
    private RightOfUseMappingRules() {}

    public static RightOfUseMappingValidator defaultRightOfUseMappingValidator() {
        return new RightOfUseMappingValidator(
                new ArrayList<>(List.of(
                        new RightOfUseMappingCodeLengthRule(32),
                        new RightOfUseMappingAllowedLabelRule(new ArrayList<>(List.of("seasonal", "adaptive", "fallback"))),
                        new RightOfUseMappingStartsAtRangeRule(120, 1000))));
    }
}
