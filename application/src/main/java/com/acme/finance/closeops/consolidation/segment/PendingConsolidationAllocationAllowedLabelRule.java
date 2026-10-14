package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationAllocationAllowedLabelRule(
        List<String> allowed) implements PendingConsolidationAllocationRule {
    @Override
    public List<String> check(PendingConsolidationAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is duplicated", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
