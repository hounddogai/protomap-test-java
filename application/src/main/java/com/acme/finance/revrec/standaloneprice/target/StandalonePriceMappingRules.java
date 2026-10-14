package com.acme.finance.revrec.standaloneprice.target;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceMappingRules {
    private StandalonePriceMappingRules() {}

    public static StandalonePriceMappingValidator defaultStandalonePriceMappingValidator() {
        return new StandalonePriceMappingValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceMappingCodeLengthRule(3600),
                        new StandalonePriceMappingRequiredCodeRule("standalone price mapping needs this field"),
                        new StandalonePriceMappingRequiredSourceRule("standalone price mapping needs a value"),
                        new StandalonePriceMappingCountryLengthRule(86400))));
    }
}
