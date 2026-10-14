package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback plan version allocations. Empty fields match all. */
public record FallbackPlanVersionAllocationQuery(
        String label,
        double minInterestRate,
        List<String> statuses,
        int limit) {
    public boolean matches(FallbackPlanVersionAllocation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackPlanVersionAllocation> apply(List<FallbackPlanVersionAllocation> items) {
        List<FallbackPlanVersionAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
