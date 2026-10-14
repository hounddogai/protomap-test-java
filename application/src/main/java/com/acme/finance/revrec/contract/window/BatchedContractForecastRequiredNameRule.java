package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedContractForecastRequiredNameRule(String message) implements BatchedContractForecastRule {
    @Override
    public List<String> check(BatchedContractForecast item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
