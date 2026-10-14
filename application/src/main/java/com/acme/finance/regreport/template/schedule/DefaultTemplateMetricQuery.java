package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default template metrics. Empty fields match all. */
public record DefaultTemplateMetricQuery(String region, double minAmount, List<String> statuses, int limit) {
    public boolean matches(DefaultTemplateMetric item) {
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

    public List<DefaultTemplateMetric> apply(List<DefaultTemplateMetric> items) {
        List<DefaultTemplateMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
