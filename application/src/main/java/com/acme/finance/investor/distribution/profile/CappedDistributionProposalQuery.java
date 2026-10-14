package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped distribution proposals. Empty fields match all. */
public record CappedDistributionProposalQuery(String category, int minRevision, List<String> statuses, int limit) {
    public boolean matches(CappedDistributionProposal item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<CappedDistributionProposal> apply(List<CappedDistributionProposal> items) {
        List<CappedDistributionProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
