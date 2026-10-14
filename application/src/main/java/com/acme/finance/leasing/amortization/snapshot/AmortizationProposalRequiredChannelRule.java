package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AmortizationProposalRequiredChannelRule(String message) implements AmortizationProposalRule {
    @Override
    public List<String> check(AmortizationProposal item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
