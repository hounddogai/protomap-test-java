package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationMappingAllowedLabelRule(List<String> allowed) implements AllocationMappingRule {
    @Override
    public List<String> check(AllocationMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
