package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachOverrideApprovedGuardRule(double limit) implements PrimaryPolicyBreachOverrideRule {
    @Override
    public List<String> check(PrimaryPolicyBreachOverride item) {
        if (item.isApproved() && item.getFxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("fx rate %s exceeds %s while approved", item.getFxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
