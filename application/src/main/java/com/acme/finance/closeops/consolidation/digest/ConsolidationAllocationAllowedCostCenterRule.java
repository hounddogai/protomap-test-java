package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationAllocationAllowedCostCenterRule(
        List<String> allowed) implements ConsolidationAllocationRule {
    @Override
    public List<String> check(ConsolidationAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is too long", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
