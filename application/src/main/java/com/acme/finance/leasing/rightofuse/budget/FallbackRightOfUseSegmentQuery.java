package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback right of use segments. Empty fields match all. */
public record FallbackRightOfUseSegmentQuery(String region, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(FallbackRightOfUseSegment item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackRightOfUseSegment> apply(List<FallbackRightOfUseSegment> items) {
        List<FallbackRightOfUseSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
