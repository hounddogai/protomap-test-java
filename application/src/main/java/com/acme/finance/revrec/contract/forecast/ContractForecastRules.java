package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ContractForecastRules {
    private ContractForecastRules() {}

    public static ContractForecastValidator defaultContractForecastValidator() {
        return new ContractForecastValidator(
                new ArrayList<>(List.of(
                        new ContractForecastTitleLengthRule(32),
                        new ContractForecastAllowedLabelRule(new ArrayList<>()),
                        new ContractForecastVisibleGuardRule(80))));
    }
}
