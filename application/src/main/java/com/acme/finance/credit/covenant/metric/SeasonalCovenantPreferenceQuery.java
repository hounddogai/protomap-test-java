package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal covenant preferences. Empty fields match all. */
public record SeasonalCovenantPreferenceQuery(String channel, int minLimit, List<String> statuses, int limit) {
    public boolean matches(SeasonalCovenantPreference item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalCovenantPreference> apply(List<SeasonalCovenantPreference> items) {
        List<SeasonalCovenantPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
