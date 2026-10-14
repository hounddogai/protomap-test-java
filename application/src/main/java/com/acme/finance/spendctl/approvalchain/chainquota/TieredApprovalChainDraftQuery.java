package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered approval chain drafts. Empty fields match all. */
public record TieredApprovalChainDraftQuery(String segment, double minBudget, List<String> statuses, int limit) {
    public boolean matches(TieredApprovalChainDraft item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<TieredApprovalChainDraft> apply(List<TieredApprovalChainDraft> items) {
        List<TieredApprovalChainDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
