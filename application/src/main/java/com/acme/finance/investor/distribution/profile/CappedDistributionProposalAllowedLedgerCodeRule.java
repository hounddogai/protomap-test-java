package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedDistributionProposalAllowedLedgerCodeRule(
        List<String> allowed) implements CappedDistributionProposalRule {
    @Override
    public List<String> check(CappedDistributionProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is missing", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
