package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ForecastScoreAllowedPhoneRule(List<String> allowed) implements ForecastScoreRule {
    @Override
    public List<String> check(ForecastScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is not allowed", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
