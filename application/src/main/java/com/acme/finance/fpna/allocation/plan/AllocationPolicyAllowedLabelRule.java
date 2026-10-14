package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationPolicyAllowedLabelRule(List<String> allowed) implements AllocationPolicyRule {
    @Override
    public List<String> check(AllocationPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is missing", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
