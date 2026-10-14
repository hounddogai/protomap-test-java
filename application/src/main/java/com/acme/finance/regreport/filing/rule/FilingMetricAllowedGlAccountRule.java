package com.acme.finance.regreport.filing.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingMetricAllowedGlAccountRule(List<String> allowed) implements FilingMetricRule {
    @Override
    public List<String> check(FilingMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is inconsistent", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
