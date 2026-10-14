package com.acme.finance.investor.nav.claim;

import java.util.ArrayList;
import java.util.List;

public record TieredNavProposalCodeLengthRule(int maxLength) implements TieredNavProposalRule {
    @Override
    public List<String> check(TieredNavProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
