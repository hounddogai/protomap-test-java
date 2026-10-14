package com.acme.finance.fpna.driver.plan;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverForecastCodeLengthRule(int maxLength) implements TieredDriverForecastRule {
    @Override
    public List<String> check(TieredDriverForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
