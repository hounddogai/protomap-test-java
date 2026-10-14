package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryLimitBreachCheckpointAllowedCodeRule(
        List<String> allowed) implements PrimaryLimitBreachCheckpointRule {
    @Override
    public List<String> check(PrimaryLimitBreachCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
