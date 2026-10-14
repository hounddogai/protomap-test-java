package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted spend limit proposals. Empty fields match all. */
public record WeightedSpendLimitProposalQuery(String source, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(WeightedSpendLimitProposal item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedSpendLimitProposal> apply(List<WeightedSpendLimitProposal> items) {
        List<WeightedSpendLimitProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
