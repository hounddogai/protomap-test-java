package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public final class GlobalNexusDigestRules {
    private GlobalNexusDigestRules() {}

    public static GlobalNexusDigestValidator defaultGlobalNexusDigestValidator() {
        return new GlobalNexusDigestValidator(
                new ArrayList<>(List.of(
                        new GlobalNexusDigestRequiredTitleRule("global nexus digest needs a value"),
                        new GlobalNexusDigestAllowedTitleRule(new ArrayList<>(List.of("capped", "scheduled"))),
                        new GlobalNexusDigestRequiredCodeRule("global nexus digest needs a value"),
                        new GlobalNexusDigestCodeLengthRule(16),
                        new GlobalNexusDigestTitleLengthRule(16))));
    }
}
