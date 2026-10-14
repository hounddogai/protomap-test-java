package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending lease proposals. Empty fields match all. */
public record PendingLeaseProposalQuery(String region, double minBudget, List<String> statuses, int limit) {
    public boolean matches(PendingLeaseProposal item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingLeaseProposal> apply(List<PendingLeaseProposal> items) {
        List<PendingLeaseProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
