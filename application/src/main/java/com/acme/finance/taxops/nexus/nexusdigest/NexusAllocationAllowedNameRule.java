package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NexusAllocationAllowedNameRule(List<String> allowed) implements NexusAllocationRule {
    @Override
    public List<String> check(NexusAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
