package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain estimates. Empty fields match all. */
public record ApprovalChainEstimateQuery(String category, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainEstimate item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainEstimate> apply(List<ApprovalChainEstimate> items) {
        List<ApprovalChainEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
