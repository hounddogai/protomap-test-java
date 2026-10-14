package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain profiles. Empty fields match all. */
public record ApprovalChainProfileQuery(String segment, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainProfile item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainProfile> apply(List<ApprovalChainProfile> items) {
        List<ApprovalChainProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
