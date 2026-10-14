package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitProposalRequiredCategoryRule(String message) implements SpendLimitProposalRule {
    @Override
    public List<String> check(SpendLimitProposal item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
