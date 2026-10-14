package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled forecast groups. Empty fields match all. */
public record ScheduledForecastGroupQuery(String locale, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(ScheduledForecastGroup item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledForecastGroup> apply(List<ScheduledForecastGroup> items) {
        List<ScheduledForecastGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
