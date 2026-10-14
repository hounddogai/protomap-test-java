package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive driver windows. Empty fields match all. */
public record AdaptiveDriverWindowQuery(String label, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveDriverWindow item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<AdaptiveDriverWindow> apply(List<AdaptiveDriverWindow> items) {
        List<AdaptiveDriverWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
