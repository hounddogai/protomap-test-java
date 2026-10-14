package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered approval chain estimates. Empty fields match all. */
public record TieredApprovalChainEstimateQuery(String title, double minRate, List<String> statuses, int limit) {
    public boolean matches(TieredApprovalChainEstimate item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredApprovalChainEstimate> apply(List<TieredApprovalChainEstimate> items) {
        List<TieredApprovalChainEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
