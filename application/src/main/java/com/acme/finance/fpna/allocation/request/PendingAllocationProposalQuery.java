package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending allocation proposals. Empty fields match all. */
public record PendingAllocationProposalQuery(String title, double minScore, List<String> statuses, int limit) {
    public boolean matches(PendingAllocationProposal item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingAllocationProposal> apply(List<PendingAllocationProposal> items) {
        List<PendingAllocationProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
