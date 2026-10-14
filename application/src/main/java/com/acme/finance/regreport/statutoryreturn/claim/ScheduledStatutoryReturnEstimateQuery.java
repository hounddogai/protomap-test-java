package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled statutory return estimates. Empty fields match all. */
public record ScheduledStatutoryReturnEstimateQuery(
        String title,
        double minFloorValue,
        List<String> statuses,
        int limit) {
    public boolean matches(ScheduledStatutoryReturnEstimate item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledStatutoryReturnEstimate> apply(List<ScheduledStatutoryReturnEstimate> items) {
        List<ScheduledStatutoryReturnEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
