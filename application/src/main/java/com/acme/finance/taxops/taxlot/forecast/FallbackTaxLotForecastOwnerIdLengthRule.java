package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxLotForecastOwnerIdLengthRule(int maxLength) implements FallbackTaxLotForecastRule {
    @Override
    public List<String> check(FallbackTaxLotForecast item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
