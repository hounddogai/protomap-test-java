package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record TieredPolicyBreachScoreActiveGuardRule(int limit) implements TieredPolicyBreachScoreRule {
    @Override
    public List<String> check(TieredPolicyBreachScore item) {
        if (item.isActive() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while active", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
