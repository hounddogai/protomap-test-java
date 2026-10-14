package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAssignmentAllowedSourceRule(List<String> allowed) implements PurchaseCardAssignmentRule {
    @Override
    public List<String> check(PurchaseCardAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is inconsistent", item.getSource())));
        }
        return new ArrayList<>();
    }
}
