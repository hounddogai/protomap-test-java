package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary distribution proposals. Empty fields match all. */
public record PrimaryDistributionProposalQuery(String title, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(PrimaryDistributionProposal item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryDistributionProposal> apply(List<PrimaryDistributionProposal> items) {
        List<PrimaryDistributionProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
