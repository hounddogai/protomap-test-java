package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual exposure policies. Empty fields match all. */
public record ManualExposurePolicyQuery(String segment, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(ManualExposurePolicy item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualExposurePolicy> apply(List<ManualExposurePolicy> items) {
        List<ManualExposurePolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
