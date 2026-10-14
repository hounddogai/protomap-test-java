package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record BatchedProvisionForecastRequiredLabelRule(String message) implements BatchedProvisionForecastRule {
    @Override
    public List<String> check(BatchedProvisionForecast item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
