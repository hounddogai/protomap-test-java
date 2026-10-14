package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects renewal preferences. Empty fields match all. */
public record RenewalPreferenceQuery(String region, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(RenewalPreference item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RenewalPreference> apply(List<RenewalPreference> items) {
        List<RenewalPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
