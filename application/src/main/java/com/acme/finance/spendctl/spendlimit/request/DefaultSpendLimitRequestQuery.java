package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default spend limit requests. Empty fields match all. */
public record DefaultSpendLimitRequestQuery(String label, double minAmount, List<String> statuses, int limit) {
    public boolean matches(DefaultSpendLimitRequest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultSpendLimitRequest> apply(List<DefaultSpendLimitRequest> items) {
        List<DefaultSpendLimitRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
