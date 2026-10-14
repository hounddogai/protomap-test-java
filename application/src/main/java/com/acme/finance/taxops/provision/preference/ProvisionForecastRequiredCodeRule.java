package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;

public record ProvisionForecastRequiredCodeRule(String message) implements ProvisionForecastRule {
    @Override
    public List<String> check(ProvisionForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
