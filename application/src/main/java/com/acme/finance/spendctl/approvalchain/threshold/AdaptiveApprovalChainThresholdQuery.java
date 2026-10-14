package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive approval chain thresholds. Empty fields match all. */
public record AdaptiveApprovalChainThresholdQuery(String name, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(AdaptiveApprovalChainThreshold item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveApprovalChainThreshold> apply(List<AdaptiveApprovalChainThreshold> items) {
        List<AdaptiveApprovalChainThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
