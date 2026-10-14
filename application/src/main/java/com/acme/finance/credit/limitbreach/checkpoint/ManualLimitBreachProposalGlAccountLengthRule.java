package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachProposalGlAccountLengthRule(int maxLength) implements ManualLimitBreachProposalRule {
    @Override
    public List<String> check(ManualLimitBreachProposal item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
