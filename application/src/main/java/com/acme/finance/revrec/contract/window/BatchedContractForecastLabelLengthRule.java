package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedContractForecastLabelLengthRule(int maxLength) implements BatchedContractForecastRule {
    @Override
    public List<String> check(BatchedContractForecast item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
