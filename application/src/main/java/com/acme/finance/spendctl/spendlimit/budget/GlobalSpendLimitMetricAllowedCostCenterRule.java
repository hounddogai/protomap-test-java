package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitMetricAllowedCostCenterRule(List<String> allowed) implements GlobalSpendLimitMetricRule {
    @Override
    public List<String> check(GlobalSpendLimitMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is inconsistent", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
