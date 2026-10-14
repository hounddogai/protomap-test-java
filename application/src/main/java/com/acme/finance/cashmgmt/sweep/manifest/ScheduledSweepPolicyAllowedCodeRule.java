package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledSweepPolicyAllowedCodeRule(List<String> allowed) implements ScheduledSweepPolicyRule {
    @Override
    public List<String> check(ScheduledSweepPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
