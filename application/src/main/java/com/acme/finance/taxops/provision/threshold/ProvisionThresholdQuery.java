package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects provision thresholds. Empty fields match all. */
public record ProvisionThresholdQuery(String segment, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(ProvisionThreshold item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ProvisionThreshold> apply(List<ProvisionThreshold> items) {
        List<ProvisionThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
