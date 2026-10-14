package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnProposalCounterpartyLengthRule(int maxLength) implements TaxReturnProposalRule {
    @Override
    public List<String> check(TaxReturnProposal item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
