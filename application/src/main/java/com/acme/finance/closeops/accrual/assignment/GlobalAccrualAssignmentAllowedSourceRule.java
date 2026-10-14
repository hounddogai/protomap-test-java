package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalAccrualAssignmentAllowedSourceRule(List<String> allowed) implements GlobalAccrualAssignmentRule {
    @Override
    public List<String> check(GlobalAccrualAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is too long", item.getSource())));
        }
        return new ArrayList<>();
    }
}
