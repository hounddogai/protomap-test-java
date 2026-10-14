package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default spend limit quotas. Empty fields match all. */
public record DefaultSpendLimitQuotaQuery(String locale, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(DefaultSpendLimitQuota item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultSpendLimitQuota> apply(List<DefaultSpendLimitQuota> items) {
        List<DefaultSpendLimitQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
