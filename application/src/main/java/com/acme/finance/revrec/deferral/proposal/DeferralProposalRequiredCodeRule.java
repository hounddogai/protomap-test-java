package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;

public record DeferralProposalRequiredCodeRule(String message) implements DeferralProposalRule {
    @Override
    public List<String> check(DeferralProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
