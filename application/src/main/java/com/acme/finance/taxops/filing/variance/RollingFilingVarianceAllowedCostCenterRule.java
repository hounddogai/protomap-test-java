package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingFilingVarianceAllowedCostCenterRule(List<String> allowed) implements RollingFilingVarianceRule {
    @Override
    public List<String> check(RollingFilingVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is below minimum", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
