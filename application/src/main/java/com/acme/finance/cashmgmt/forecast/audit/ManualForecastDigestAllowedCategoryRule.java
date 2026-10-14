package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualForecastDigestAllowedCategoryRule(List<String> allowed) implements ManualForecastDigestRule {
    @Override
    public List<String> check(ManualForecastDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is out of range", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
