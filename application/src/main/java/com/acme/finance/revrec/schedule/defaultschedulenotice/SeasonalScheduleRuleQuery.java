package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal schedule rules. Empty fields match all. */
public record SeasonalScheduleRuleQuery(String name, double minExposure, List<String> statuses, int limit) {
    public boolean matches(SeasonalScheduleRule item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getExposure() < minExposure) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalScheduleRule> apply(List<SeasonalScheduleRule> items) {
        List<SeasonalScheduleRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
