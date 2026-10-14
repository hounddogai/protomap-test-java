package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AmortizationProposalSummaryLengthRule(int maxLength) implements AmortizationProposalRule {
    @Override
    public List<String> check(AmortizationProposal item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
