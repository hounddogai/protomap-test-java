package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy rating proposals. Empty fields match all. */
public record LegacyRatingProposalQuery(String unit, double minBudget, List<String> statuses, int limit) {
    public boolean matches(LegacyRatingProposal item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<LegacyRatingProposal> apply(List<LegacyRatingProposal> items) {
        List<LegacyRatingProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
