package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachProposalRequiredCostCenterRule(String message) implements ManualLimitBreachProposalRule {
    @Override
    public List<String> check(ManualLimitBreachProposal item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
