package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict approval chain summaries. Empty fields match all. */
public record StrictApprovalChainSummaryQuery(String title, int minRetries, List<String> statuses, int limit) {
    public boolean matches(StrictApprovalChainSummary item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictApprovalChainSummary> apply(List<StrictApprovalChainSummary> items) {
        List<StrictApprovalChainSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
