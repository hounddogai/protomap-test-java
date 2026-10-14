package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitProposalLedgerCodeLengthRule(int maxLength) implements WeightedSpendLimitProposalRule {
    @Override
    public List<String> check(WeightedSpendLimitProposal item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
