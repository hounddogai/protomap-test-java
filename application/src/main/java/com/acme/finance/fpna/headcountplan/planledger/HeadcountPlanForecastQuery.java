package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects headcount plan forecasts. Empty fields match all. */
public record HeadcountPlanForecastQuery(String region, double minAmount, List<String> statuses, int limit) {
    public boolean matches(HeadcountPlanForecast item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<HeadcountPlanForecast> apply(List<HeadcountPlanForecast> items) {
        List<HeadcountPlanForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
