package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects remeasurement assignments. Empty fields match all. */
public record RemeasurementAssignmentQuery(String source, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(RemeasurementAssignment item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RemeasurementAssignment> apply(List<RemeasurementAssignment> items) {
        List<RemeasurementAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
