package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverForecastNameLengthRule(int maxLength) implements TieredDriverForecastRule {
    @Override
    public List<String> check(TieredDriverForecast item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
