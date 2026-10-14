package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped elimination claims. Empty fields match all. */
public record CappedEliminationClaimQuery(String title, int minRevision, List<String> statuses, int limit) {
    public boolean matches(CappedEliminationClaim item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<CappedEliminationClaim> apply(List<CappedEliminationClaim> items) {
        List<CappedEliminationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
