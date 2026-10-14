package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionBudgetAllowedRegionRule(List<String> allowed) implements ManualPlanVersionBudgetRule {
    @Override
    public List<String> check(ManualPlanVersionBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is blocked", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
