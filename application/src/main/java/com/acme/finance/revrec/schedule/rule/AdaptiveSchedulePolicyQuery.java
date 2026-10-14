package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive schedule policies. Empty fields match all. */
public record AdaptiveSchedulePolicyQuery(String label, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(AdaptiveSchedulePolicy item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveSchedulePolicy> apply(List<AdaptiveSchedulePolicy> items) {
        List<AdaptiveSchedulePolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
