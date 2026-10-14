package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global nexus estimates. Empty fields match all. */
public record GlobalNexusEstimateQuery(String region, int minPriority, List<String> statuses, int limit) {
    public boolean matches(GlobalNexusEstimate item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalNexusEstimate> apply(List<GlobalNexusEstimate> items) {
        List<GlobalNexusEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
