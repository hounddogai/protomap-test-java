package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record EliminationCheckpointAllowedOwnerIdRule(List<String> allowed) implements EliminationCheckpointRule {
    @Override
    public List<String> check(EliminationCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is above maximum", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
