package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled right of use requests. Empty fields match all. */
public record ScheduledRightOfUseRequestQuery(String label, double minExposure, List<String> statuses, int limit) {
    public boolean matches(ScheduledRightOfUseRequest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledRightOfUseRequest> apply(List<ScheduledRightOfUseRequest> items) {
        List<ScheduledRightOfUseRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
