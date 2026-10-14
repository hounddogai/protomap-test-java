package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects remeasurement allocations. Empty fields match all. */
public record RemeasurementAllocationQuery(String source, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(RemeasurementAllocation item) {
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

    public List<RemeasurementAllocation> apply(List<RemeasurementAllocation> items) {
        List<RemeasurementAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
