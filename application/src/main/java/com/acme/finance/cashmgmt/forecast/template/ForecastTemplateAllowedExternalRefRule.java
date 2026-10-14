package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ForecastTemplateAllowedExternalRefRule(List<String> allowed) implements ForecastTemplateRule {
    @Override
    public List<String> check(ForecastTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is missing", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
