package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global commitment proposals. Empty fields match all. */
public record GlobalCommitmentProposalQuery(String title, int minLimit, List<String> statuses, int limit) {
    public boolean matches(GlobalCommitmentProposal item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalCommitmentProposal> apply(List<GlobalCommitmentProposal> items) {
        List<GlobalCommitmentProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
