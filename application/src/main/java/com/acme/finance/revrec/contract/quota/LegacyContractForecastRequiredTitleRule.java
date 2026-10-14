package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record LegacyContractForecastRequiredTitleRule(String message) implements LegacyContractForecastRule {
    @Override
    public List<String> check(LegacyContractForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
