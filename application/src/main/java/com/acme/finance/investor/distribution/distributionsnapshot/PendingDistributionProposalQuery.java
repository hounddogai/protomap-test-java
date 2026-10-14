package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending distribution proposals. Empty fields match all. */
public record PendingDistributionProposalQuery(String title, int minLimit, List<String> statuses, int limit) {
    public boolean matches(PendingDistributionProposal item) {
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

    public List<PendingDistributionProposal> apply(List<PendingDistributionProposal> items) {
        List<PendingDistributionProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
