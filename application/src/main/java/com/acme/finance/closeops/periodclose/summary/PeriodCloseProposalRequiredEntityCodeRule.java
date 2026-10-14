package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseProposalRequiredEntityCodeRule(String message) implements PeriodCloseProposalRule {
    @Override
    public List<String> check(PeriodCloseProposal item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
