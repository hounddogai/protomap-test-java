package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationAllocationAllowedNameRule(List<String> allowed) implements ReconciliationAllocationRule {
    @Override
    public List<String> check(ReconciliationAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is missing", item.getName())));
        }
        return new ArrayList<>();
    }
}
