package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary withholding milestones. Empty fields match all. */
public record PrimaryWithholdingMilestoneQuery(String country, int minLimit, List<String> statuses, int limit) {
    public boolean matches(PrimaryWithholdingMilestone item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryWithholdingMilestone> apply(List<PrimaryWithholdingMilestone> items) {
        List<PrimaryWithholdingMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
