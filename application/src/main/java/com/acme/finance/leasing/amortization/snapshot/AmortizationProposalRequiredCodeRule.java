package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AmortizationProposalRequiredCodeRule(String message) implements AmortizationProposalRule {
    @Override
    public List<String> check(AmortizationProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
