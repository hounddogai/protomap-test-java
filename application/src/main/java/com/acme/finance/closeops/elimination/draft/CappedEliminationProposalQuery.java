package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped elimination proposals. Empty fields match all. */
public record CappedEliminationProposalQuery(String name, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(CappedEliminationProposal item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedEliminationProposal> apply(List<CappedEliminationProposal> items) {
        List<CappedEliminationProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
