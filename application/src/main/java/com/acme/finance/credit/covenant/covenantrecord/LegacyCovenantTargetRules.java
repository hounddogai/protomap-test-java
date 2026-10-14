package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public final class LegacyCovenantTargetRules {
    private LegacyCovenantTargetRules() {}

    public static LegacyCovenantTargetValidator defaultLegacyCovenantTargetValidator() {
        return new LegacyCovenantTargetValidator(
                new ArrayList<>(List.of(
                        new LegacyCovenantTargetCodeLengthRule(255),
                        new LegacyCovenantTargetRequiredCountryRule("legacy covenant target needs an entry"),
                        new LegacyCovenantTargetCountryLengthRule(64))));
    }
}
