package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default spend limit claims. Empty fields match all. */
public record DefaultSpendLimitClaimQuery(String label, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(DefaultSpendLimitClaim item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultSpendLimitClaim> apply(List<DefaultSpendLimitClaim> items) {
        List<DefaultSpendLimitClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
