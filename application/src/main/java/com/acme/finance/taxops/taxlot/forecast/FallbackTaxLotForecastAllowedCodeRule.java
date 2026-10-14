package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackTaxLotForecastAllowedCodeRule(List<String> allowed) implements FallbackTaxLotForecastRule {
    @Override
    public List<String> check(FallbackTaxLotForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
