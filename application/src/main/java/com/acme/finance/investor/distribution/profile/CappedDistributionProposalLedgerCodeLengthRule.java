package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record CappedDistributionProposalLedgerCodeLengthRule(int maxLength) implements CappedDistributionProposalRule {
    @Override
    public List<String> check(CappedDistributionProposal item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
