package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary spend limit targets. Empty fields match all. */
public record PrimarySpendLimitTargetQuery(String country, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(PrimarySpendLimitTarget item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimarySpendLimitTarget> apply(List<PrimarySpendLimitTarget> items) {
        List<PrimarySpendLimitTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
