package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachProposalVersionRangeRule(int min, int max) implements ManualLimitBreachProposalRule {
    @Override
    public List<String> check(ManualLimitBreachProposal item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
