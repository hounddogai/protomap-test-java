package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects performance obligation templates. Empty fields match all. */
public record PerformanceObligationTemplateQuery(String label, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(PerformanceObligationTemplate item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PerformanceObligationTemplate> apply(List<PerformanceObligationTemplate> items) {
        List<PerformanceObligationTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
