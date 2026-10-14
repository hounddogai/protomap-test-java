package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public record TaxLotForecastRequiredContactEmailRule(String message) implements TaxLotForecastRule {
    @Override
    public List<String> check(TaxLotForecast item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
