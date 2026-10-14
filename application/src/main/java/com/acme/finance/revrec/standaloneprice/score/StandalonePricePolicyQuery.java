package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price policies. Empty fields match all. */
public record StandalonePricePolicyQuery(String name, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(StandalonePricePolicy item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StandalonePricePolicy> apply(List<StandalonePricePolicy> items) {
        List<StandalonePricePolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
