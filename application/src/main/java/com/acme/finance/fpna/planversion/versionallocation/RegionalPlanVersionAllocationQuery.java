package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional plan version allocations. Empty fields match all. */
public record RegionalPlanVersionAllocationQuery(String label, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(RegionalPlanVersionAllocation item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalPlanVersionAllocation> apply(List<RegionalPlanVersionAllocation> items) {
        List<RegionalPlanVersionAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
