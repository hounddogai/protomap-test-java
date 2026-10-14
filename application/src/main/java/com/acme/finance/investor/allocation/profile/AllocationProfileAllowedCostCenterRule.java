package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationProfileAllowedCostCenterRule(List<String> allowed) implements AllocationProfileRule {
    @Override
    public List<String> check(AllocationProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is out of range", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
