package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects driver preferences. Empty fields match all. */
public record DriverPreferenceQuery(String country, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(DriverPreference item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<DriverPreference> apply(List<DriverPreference> items) {
        List<DriverPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
