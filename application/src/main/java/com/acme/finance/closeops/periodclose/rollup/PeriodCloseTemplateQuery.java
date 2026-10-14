package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects period close templates. Empty fields match all. */
public record PeriodCloseTemplateQuery(String name, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(PeriodCloseTemplate item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PeriodCloseTemplate> apply(List<PeriodCloseTemplate> items) {
        List<PeriodCloseTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
