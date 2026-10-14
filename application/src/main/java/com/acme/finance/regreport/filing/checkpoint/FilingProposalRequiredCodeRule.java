package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record FilingProposalRequiredCodeRule(String message) implements FilingProposalRule {
    @Override
    public List<String> check(FilingProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
