package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedReconciliationCycleAllowedCodeRule(
        List<String> allowed) implements BatchedReconciliationCycleRule {
    @Override
    public List<String> check(BatchedReconciliationCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
