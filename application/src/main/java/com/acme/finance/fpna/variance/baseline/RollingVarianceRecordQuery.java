package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling variance records. Empty fields match all. */
public record RollingVarianceRecordQuery(String segment, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(RollingVarianceRecord item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingVarianceRecord> apply(List<RollingVarianceRecord> items) {
        List<RollingVarianceRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
