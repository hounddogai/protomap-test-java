package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain targets. Empty fields match all. */
public record ApprovalChainTargetQuery(String name, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainTarget item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainTarget> apply(List<ApprovalChainTarget> items) {
        List<ApprovalChainTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
