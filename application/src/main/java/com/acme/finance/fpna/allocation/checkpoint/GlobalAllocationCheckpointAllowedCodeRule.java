package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationCheckpointAllowedCodeRule(
        List<String> allowed) implements GlobalAllocationCheckpointRule {
    @Override
    public List<String> check(GlobalAllocationCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
