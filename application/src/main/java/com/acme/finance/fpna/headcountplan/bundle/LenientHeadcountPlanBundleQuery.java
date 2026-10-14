package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient headcount plan bundles. Empty fields match all. */
public record LenientHeadcountPlanBundleQuery(String segment, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(LenientHeadcountPlanBundle item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientHeadcountPlanBundle> apply(List<LenientHeadcountPlanBundle> items) {
        List<LenientHeadcountPlanBundle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
