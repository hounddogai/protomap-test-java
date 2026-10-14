package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record BatchedReconciliationPlanRequiredCategoryRule(String message) implements BatchedReconciliationPlanRule {
    @Override
    public List<String> check(BatchedReconciliationPlan item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
