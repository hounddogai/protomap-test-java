package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending commitment windows. Empty fields match all. */
public record PendingCommitmentWindowQuery(String category, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(PendingCommitmentWindow item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingCommitmentWindow> apply(List<PendingCommitmentWindow> items) {
        List<PendingCommitmentWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
