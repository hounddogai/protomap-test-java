package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingDistributionProposalAllowedTitleRule(
        List<String> allowed) implements PendingDistributionProposalRule {
    @Override
    public List<String> check(PendingDistributionProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is blocked", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
