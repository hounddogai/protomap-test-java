package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped provision windows. Empty fields match all. */
public record CappedProvisionWindowQuery(String category, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(CappedProvisionWindow item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<CappedProvisionWindow> apply(List<CappedProvisionWindow> items) {
        List<CappedProvisionWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
