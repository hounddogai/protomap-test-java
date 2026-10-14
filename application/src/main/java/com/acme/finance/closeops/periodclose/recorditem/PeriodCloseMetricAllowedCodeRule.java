package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PeriodCloseMetricAllowedCodeRule(List<String> allowed) implements PeriodCloseMetricRule {
    @Override
    public List<String> check(PeriodCloseMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
