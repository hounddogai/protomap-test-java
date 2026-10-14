package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ForecastRollupAllowedExternalRefRule(List<String> allowed) implements ForecastRollupRule {
    @Override
    public List<String> check(ForecastRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is missing", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
