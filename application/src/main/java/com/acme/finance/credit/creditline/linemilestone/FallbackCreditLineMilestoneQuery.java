package com.acme.finance.credit.creditline.linemilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback credit line milestones. Empty fields match all. */
public record FallbackCreditLineMilestoneQuery(String country, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(FallbackCreditLineMilestone item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackCreditLineMilestone> apply(List<FallbackCreditLineMilestone> items) {
        List<FallbackCreditLineMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
