package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public record RenewalProposalLabelLengthRule(int maxLength) implements RenewalProposalRule {
    @Override
    public List<String> check(RenewalProposal item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
