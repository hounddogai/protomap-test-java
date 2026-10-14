package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain quotas. Empty fields match all. */
public record ApprovalChainQuotaQuery(String country, double minRatio, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainQuota item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ApprovalChainQuota> apply(List<ApprovalChainQuota> items) {
        List<ApprovalChainQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
