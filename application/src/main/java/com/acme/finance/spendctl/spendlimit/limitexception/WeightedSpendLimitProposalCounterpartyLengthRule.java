package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitProposalCounterpartyLengthRule(
        int maxLength) implements WeightedSpendLimitProposalRule {
    @Override
    public List<String> check(WeightedSpendLimitProposal item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
