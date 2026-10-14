package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default provision preferences. Empty fields match all. */
public record DefaultProvisionPreferenceQuery(String name, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(DefaultProvisionPreference item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultProvisionPreference> apply(List<DefaultProvisionPreference> items) {
        List<DefaultProvisionPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
