package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict spend limit proposals. Empty fields match all. */
public record StrictSpendLimitProposalQuery(String region, double minCost, List<String> statuses, int limit) {
    public boolean matches(StrictSpendLimitProposal item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictSpendLimitProposal> apply(List<StrictSpendLimitProposal> items) {
        List<StrictSpendLimitProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
