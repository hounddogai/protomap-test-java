package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record LegacyNavProposalCodeLengthRule(int maxLength) implements LegacyNavProposalRule {
    @Override
    public List<String> check(LegacyNavProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
