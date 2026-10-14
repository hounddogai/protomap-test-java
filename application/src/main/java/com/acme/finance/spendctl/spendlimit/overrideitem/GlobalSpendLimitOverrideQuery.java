package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global spend limit overrides. Empty fields match all. */
public record GlobalSpendLimitOverrideQuery(String channel, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(GlobalSpendLimitOverride item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalSpendLimitOverride> apply(List<GlobalSpendLimitOverride> items) {
        List<GlobalSpendLimitOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
