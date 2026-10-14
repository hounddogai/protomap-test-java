package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global sweep assignments. Empty fields match all. */
public record GlobalSweepAssignmentQuery(String locale, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(GlobalSweepAssignment item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalSweepAssignment> apply(List<GlobalSweepAssignment> items) {
        List<GlobalSweepAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
