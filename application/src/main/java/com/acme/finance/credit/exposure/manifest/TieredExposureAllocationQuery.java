package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered exposure allocations. Empty fields match all. */
public record TieredExposureAllocationQuery(String segment, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(TieredExposureAllocation item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredExposureAllocation> apply(List<TieredExposureAllocation> items) {
        List<TieredExposureAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
