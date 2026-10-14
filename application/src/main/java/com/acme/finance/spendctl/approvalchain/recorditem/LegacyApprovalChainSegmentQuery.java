package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy approval chain segments. Empty fields match all. */
public record LegacyApprovalChainSegmentQuery(String category, double minBudget, List<String> statuses, int limit) {
    public boolean matches(LegacyApprovalChainSegment item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<LegacyApprovalChainSegment> apply(List<LegacyApprovalChainSegment> items) {
        List<LegacyApprovalChainSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
