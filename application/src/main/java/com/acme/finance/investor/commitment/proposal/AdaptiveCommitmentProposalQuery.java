package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive commitment proposals. Empty fields match all. */
public record AdaptiveCommitmentProposalQuery(String region, int minRevision, List<String> statuses, int limit) {
    public boolean matches(AdaptiveCommitmentProposal item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveCommitmentProposal> apply(List<AdaptiveCommitmentProposal> items) {
        List<AdaptiveCommitmentProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
