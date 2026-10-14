package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationAssignmentAllowedDescriptionRule(
        List<String> allowed) implements ReconciliationAssignmentRule {
    @Override
    public List<String> check(ReconciliationAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is duplicated", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
