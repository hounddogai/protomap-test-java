package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default commitment forecasts. Empty fields match all. */
public record DefaultCommitmentForecastQuery(String title, double minBudget, List<String> statuses, int limit) {
    public boolean matches(DefaultCommitmentForecast item) {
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

    public List<DefaultCommitmentForecast> apply(List<DefaultCommitmentForecast> items) {
        List<DefaultCommitmentForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
