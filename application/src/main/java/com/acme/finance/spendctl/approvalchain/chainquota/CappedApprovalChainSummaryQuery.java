package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped approval chain summaries. Empty fields match all. */
public record CappedApprovalChainSummaryQuery(String title, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(CappedApprovalChainSummary item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedApprovalChainSummary> apply(List<CappedApprovalChainSummary> items) {
        List<CappedApprovalChainSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
