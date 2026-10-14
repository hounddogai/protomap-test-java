package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictSweepCycleAllowedPhoneRule(List<String> allowed) implements StrictSweepCycleRule {
    @Override
    public List<String> check(StrictSweepCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is stale", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
