package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects template metrics. Empty fields match all. */
public record TemplateMetricQuery(String locale, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(TemplateMetric item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<TemplateMetric> apply(List<TemplateMetric> items) {
        List<TemplateMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
