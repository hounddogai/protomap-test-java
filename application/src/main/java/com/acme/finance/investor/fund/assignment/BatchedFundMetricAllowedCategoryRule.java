package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedFundMetricAllowedCategoryRule(List<String> allowed) implements BatchedFundMetricRule {
    @Override
    public List<String> check(BatchedFundMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is inconsistent", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
