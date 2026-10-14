package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseTierRules {
    private RightOfUseTierRules() {}

    public static RightOfUseTierValidator defaultRightOfUseTierValidator() {
        return new RightOfUseTierValidator(
                new ArrayList<>(List.of(
                        new RightOfUseTierRequiredLocaleRule("right of use tier needs this field"),
                        new RightOfUseTierRequiredNameRule("right of use tier needs an entry"),
                        new RightOfUseTierTagsLimitRule(32, new ArrayList<>(List.of("rolling", "strict"))),
                        new RightOfUseTierRequiredEntityCodeRule("right of use tier needs this field"),
                        new RightOfUseTierLocaleLengthRule(80))));
    }
}
