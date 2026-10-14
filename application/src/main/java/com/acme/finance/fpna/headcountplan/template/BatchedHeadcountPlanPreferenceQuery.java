package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched headcount plan preferences. Empty fields match all. */
public record BatchedHeadcountPlanPreferenceQuery(String source, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(BatchedHeadcountPlanPreference item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedHeadcountPlanPreference> apply(List<BatchedHeadcountPlanPreference> items) {
        List<BatchedHeadcountPlanPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
