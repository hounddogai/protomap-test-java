package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PlanVersionAssignmentAllowedCodeRule(List<String> allowed) implements PlanVersionAssignmentRule {
    @Override
    public List<String> check(PlanVersionAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
