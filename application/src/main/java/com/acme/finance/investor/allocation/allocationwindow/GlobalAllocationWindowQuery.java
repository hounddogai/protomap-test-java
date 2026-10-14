package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global allocation windows. Empty fields match all. */
public record GlobalAllocationWindowQuery(String locale, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(GlobalAllocationWindow item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalAllocationWindow> apply(List<GlobalAllocationWindow> items) {
        List<GlobalAllocationWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
