package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public final class LegacyContractForecastRules {
    private LegacyContractForecastRules() {}

    public static LegacyContractForecastValidator defaultLegacyContractForecastValidator() {
        return new LegacyContractForecastValidator(
                new ArrayList<>(List.of(
                        new LegacyContractForecastChecksumLengthRule(120),
                        new LegacyContractForecastRequiredCodeRule("legacy contract forecast needs a value"),
                        new LegacyContractForecastRequiredTitleRule("legacy contract forecast needs this field"),
                        new LegacyContractForecastRequiredChecksumRule("legacy contract forecast needs this field"))));
    }
}
