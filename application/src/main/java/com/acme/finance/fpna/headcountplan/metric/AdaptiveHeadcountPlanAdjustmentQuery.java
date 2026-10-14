package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive headcount plan adjustments. Empty fields match all. */
public record AdaptiveHeadcountPlanAdjustmentQuery(String country, double minScore, List<String> statuses, int limit) {
    public boolean matches(AdaptiveHeadcountPlanAdjustment item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveHeadcountPlanAdjustment> apply(List<AdaptiveHeadcountPlanAdjustment> items) {
        List<AdaptiveHeadcountPlanAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
