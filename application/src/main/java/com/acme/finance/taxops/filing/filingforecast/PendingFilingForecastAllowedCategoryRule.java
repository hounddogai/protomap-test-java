package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingFilingForecastAllowedCategoryRule(List<String> allowed) implements PendingFilingForecastRule {
    @Override
    public List<String> check(PendingFilingForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is unknown", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
