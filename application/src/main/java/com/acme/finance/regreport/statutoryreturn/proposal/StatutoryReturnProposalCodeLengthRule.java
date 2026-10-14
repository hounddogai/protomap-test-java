package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnProposalCodeLengthRule(int maxLength) implements StatutoryReturnProposalRule {
    @Override
    public List<String> check(StatutoryReturnProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
