package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered nexus estimates. Empty fields match all. */
public record TieredNexusEstimateQuery(String segment, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(TieredNexusEstimate item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<TieredNexusEstimate> apply(List<TieredNexusEstimate> items) {
        List<TieredNexusEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
