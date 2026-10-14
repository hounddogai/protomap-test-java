package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional consolidation preferences. Empty fields match all. */
public record RegionalConsolidationPreferenceQuery(String segment, double minRate, List<String> statuses, int limit) {
    public boolean matches(RegionalConsolidationPreference item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalConsolidationPreference> apply(List<RegionalConsolidationPreference> items) {
        List<RegionalConsolidationPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
