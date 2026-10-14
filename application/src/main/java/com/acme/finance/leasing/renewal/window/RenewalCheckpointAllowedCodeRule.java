package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RenewalCheckpointAllowedCodeRule(List<String> allowed) implements RenewalCheckpointRule {
    @Override
    public List<String> check(RenewalCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
