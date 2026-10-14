package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach notices. Empty fields match all. */
public record PolicyBreachNoticeQuery(String title, int minRetries, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachNotice item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachNotice> apply(List<PolicyBreachNotice> items) {
        List<PolicyBreachNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
