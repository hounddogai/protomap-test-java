package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedExposureForecastAllowedCategoryRule(List<String> allowed) implements CappedExposureForecastRule {
    @Override
    public List<String> check(CappedExposureForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is out of range", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
