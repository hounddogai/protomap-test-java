package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects schedule bundles. Empty fields match all. */
public record ScheduleBundleQuery(String source, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(ScheduleBundle item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduleBundle> apply(List<ScheduleBundle> items) {
        List<ScheduleBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
