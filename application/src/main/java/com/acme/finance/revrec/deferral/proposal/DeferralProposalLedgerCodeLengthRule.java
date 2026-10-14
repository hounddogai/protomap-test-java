package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;

public record DeferralProposalLedgerCodeLengthRule(int maxLength) implements DeferralProposalRule {
    @Override
    public List<String> check(DeferralProposal item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
