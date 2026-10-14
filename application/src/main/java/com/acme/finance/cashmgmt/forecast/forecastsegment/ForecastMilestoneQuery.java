package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects forecast milestones. Empty fields match all. */
public record ForecastMilestoneQuery(String title, double minBudget, List<String> statuses, int limit) {
    public boolean matches(ForecastMilestone item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ForecastMilestone> apply(List<ForecastMilestone> items) {
        List<ForecastMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
