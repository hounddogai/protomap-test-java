package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedDriverProposalTitleLengthRule(int maxLength) implements WeightedDriverProposalRule {
    @Override
    public List<String> check(WeightedDriverProposal item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
