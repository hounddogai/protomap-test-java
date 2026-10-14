package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RenewalMetricAllowedTitleRule(List<String> allowed) implements RenewalMetricRule {
    @Override
    public List<String> check(RenewalMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is inconsistent", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
