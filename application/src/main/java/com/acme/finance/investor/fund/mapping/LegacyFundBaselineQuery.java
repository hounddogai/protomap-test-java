package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy fund baselines. Empty fields match all. */
public record LegacyFundBaselineQuery(String title, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(LegacyFundBaseline item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<LegacyFundBaseline> apply(List<LegacyFundBaseline> items) {
        List<LegacyFundBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
