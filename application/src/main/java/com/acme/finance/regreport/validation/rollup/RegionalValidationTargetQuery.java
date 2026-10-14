package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional validation targets. Empty fields match all. */
public record RegionalValidationTargetQuery(String locale, int minPriority, List<String> statuses, int limit) {
    public boolean matches(RegionalValidationTarget item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalValidationTarget> apply(List<RegionalValidationTarget> items) {
        List<RegionalValidationTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
