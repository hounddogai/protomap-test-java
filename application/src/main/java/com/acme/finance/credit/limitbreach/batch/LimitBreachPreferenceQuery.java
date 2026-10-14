package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects limit breach preferences. Empty fields match all. */
public record LimitBreachPreferenceQuery(String channel, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(LimitBreachPreference item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LimitBreachPreference> apply(List<LimitBreachPreference> items) {
        List<LimitBreachPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
