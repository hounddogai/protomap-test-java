package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain metrics. Empty fields match all. */
public record ApprovalChainMetricQuery(String title, double minWeight, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainMetric item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainMetric> apply(List<ApprovalChainMetric> items) {
        List<ApprovalChainMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
