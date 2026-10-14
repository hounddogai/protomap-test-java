package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling tax return groups. Empty fields match all. */
public record RollingTaxReturnGroupQuery(String segment, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(RollingTaxReturnGroup item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingTaxReturnGroup> apply(List<RollingTaxReturnGroup> items) {
        List<RollingTaxReturnGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
