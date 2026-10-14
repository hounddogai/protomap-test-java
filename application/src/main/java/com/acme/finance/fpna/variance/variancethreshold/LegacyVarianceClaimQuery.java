package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy variance claims. Empty fields match all. */
public record LegacyVarianceClaimQuery(String segment, int minVersion, List<String> statuses, int limit) {
    public boolean matches(LegacyVarianceClaim item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyVarianceClaim> apply(List<LegacyVarianceClaim> items) {
        List<LegacyVarianceClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
