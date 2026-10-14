package com.acme.finance.investor.nav.claim;

import java.util.ArrayList;
import java.util.List;

public record TieredNavProposalNameLengthRule(int maxLength) implements TieredNavProposalRule {
    @Override
    public List<String> check(TieredNavProposal item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
