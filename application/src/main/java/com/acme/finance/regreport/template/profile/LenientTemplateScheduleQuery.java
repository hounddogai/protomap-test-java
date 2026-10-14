package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient template schedules. Empty fields match all. */
public record LenientTemplateScheduleQuery(String title, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(LenientTemplateSchedule item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<LenientTemplateSchedule> apply(List<LenientTemplateSchedule> items) {
        List<LenientTemplateSchedule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
