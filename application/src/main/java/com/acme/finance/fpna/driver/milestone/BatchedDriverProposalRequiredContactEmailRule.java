package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public record BatchedDriverProposalRequiredContactEmailRule(String message) implements BatchedDriverProposalRule {
    @Override
    public List<String> check(BatchedDriverProposal item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
