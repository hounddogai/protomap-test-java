package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return thresholds. Empty fields match all. */
public record StatutoryReturnThresholdQuery(String category, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnThreshold item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StatutoryReturnThreshold> apply(List<StatutoryReturnThreshold> items) {
        List<StatutoryReturnThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
