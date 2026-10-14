package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitForecastAllowedCategoryRule(List<String> allowed) implements SpendLimitForecastRule {
    @Override
    public List<String> check(SpendLimitForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is inconsistent", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
