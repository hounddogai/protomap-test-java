package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyCovenantForecastAllowedCodeRule(List<String> allowed) implements LegacyCovenantForecastRule {
    @Override
    public List<String> check(LegacyCovenantForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
