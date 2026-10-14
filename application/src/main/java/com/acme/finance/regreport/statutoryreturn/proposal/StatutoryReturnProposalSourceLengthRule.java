package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnProposalSourceLengthRule(int maxLength) implements StatutoryReturnProposalRule {
    @Override
    public List<String> check(StatutoryReturnProposal item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
