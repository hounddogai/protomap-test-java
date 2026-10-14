package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;

public record CreditLineProposalEntityCodeLengthRule(int maxLength) implements CreditLineProposalRule {
    @Override
    public List<String> check(CreditLineProposal item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
