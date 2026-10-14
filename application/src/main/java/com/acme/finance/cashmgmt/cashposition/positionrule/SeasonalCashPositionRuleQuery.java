package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal cash position rules. Empty fields match all. */
public record SeasonalCashPositionRuleQuery(String channel, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(SeasonalCashPositionRule item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<SeasonalCashPositionRule> apply(List<SeasonalCashPositionRule> items) {
        List<SeasonalCashPositionRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
