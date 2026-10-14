package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record BatchedProvisionForecastCodeLengthRule(int maxLength) implements BatchedProvisionForecastRule {
    @Override
    public List<String> check(BatchedProvisionForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
