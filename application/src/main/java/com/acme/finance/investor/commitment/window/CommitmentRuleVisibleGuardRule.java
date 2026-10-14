package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;

public record CommitmentRuleVisibleGuardRule(double limit) implements CommitmentRuleRule {
    @Override
    public List<String> check(CommitmentRule item) {
        if (item.isVisible() && item.getWeight() > limit) {
            return new ArrayList<>(List.of(
                    String.format("weight %s exceeds %s while visible", item.getWeight(), limit)));
        }
        return new ArrayList<>();
    }
}
