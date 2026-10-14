package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationEstimateAllowedLabelRule(List<String> allowed) implements ReconciliationEstimateRule {
    @Override
    public List<String> check(ReconciliationEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is stale", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
