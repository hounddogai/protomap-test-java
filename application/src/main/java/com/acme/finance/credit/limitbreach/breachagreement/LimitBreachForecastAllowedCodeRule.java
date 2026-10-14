package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LimitBreachForecastAllowedCodeRule(List<String> allowed) implements LimitBreachForecastRule {
    @Override
    public List<String> check(LimitBreachForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
