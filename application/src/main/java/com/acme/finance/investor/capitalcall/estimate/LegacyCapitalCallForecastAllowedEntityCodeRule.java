package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyCapitalCallForecastAllowedEntityCodeRule(
        List<String> allowed) implements LegacyCapitalCallForecastRule {
    @Override
    public List<String> check(LegacyCapitalCallForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is not allowed", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
