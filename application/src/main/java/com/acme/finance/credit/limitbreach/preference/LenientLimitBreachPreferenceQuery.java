package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient limit breach preferences. Empty fields match all. */
public record LenientLimitBreachPreferenceQuery(String label, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(LenientLimitBreachPreference item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientLimitBreachPreference> apply(List<LenientLimitBreachPreference> items) {
        List<LenientLimitBreachPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
