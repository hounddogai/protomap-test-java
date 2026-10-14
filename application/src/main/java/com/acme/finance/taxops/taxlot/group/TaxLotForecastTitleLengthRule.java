package com.acme.finance.taxops.taxlot.group;

import java.util.ArrayList;
import java.util.List;

public record TaxLotForecastTitleLengthRule(int maxLength) implements TaxLotForecastRule {
    @Override
    public List<String> check(TaxLotForecast item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
