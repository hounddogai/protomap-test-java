package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveEliminationCheckpointAllowedOwnerIdRule(
        List<String> allowed) implements AdaptiveEliminationCheckpointRule {
    @Override
    public List<String> check(AdaptiveEliminationCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is too long", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
