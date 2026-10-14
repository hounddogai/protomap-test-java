package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingCovenantThresholdAllowedCodeRule(List<String> allowed) implements RollingCovenantThresholdRule {
    @Override
    public List<String> check(RollingCovenantThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
