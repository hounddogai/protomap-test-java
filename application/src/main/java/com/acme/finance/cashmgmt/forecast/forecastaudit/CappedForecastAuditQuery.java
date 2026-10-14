package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped forecast audits. Empty fields match all. */
public record CappedForecastAuditQuery(String name, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(CappedForecastAudit item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedForecastAudit> apply(List<CappedForecastAudit> items) {
        List<CappedForecastAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
