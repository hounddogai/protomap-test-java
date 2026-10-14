package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary policy breach overrides. Empty fields match all. */
public record PrimaryPolicyBreachOverrideQuery(String channel, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(PrimaryPolicyBreachOverride item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryPolicyBreachOverride> apply(List<PrimaryPolicyBreachOverride> items) {
        List<PrimaryPolicyBreachOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
