package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public record TaxLotForecastRequiredCounterpartyRule(String message) implements TaxLotForecastRule {
    @Override
    public List<String> check(TaxLotForecast item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
