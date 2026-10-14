package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;

public record WithholdingProposalRequiredCodeRule(String message) implements WithholdingProposalRule {
    @Override
    public List<String> check(WithholdingProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
