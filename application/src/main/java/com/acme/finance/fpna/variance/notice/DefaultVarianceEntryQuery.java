package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default variance entries. Empty fields match all. */
public record DefaultVarianceEntryQuery(String locale, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(DefaultVarianceEntry item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<DefaultVarianceEntry> apply(List<DefaultVarianceEntry> items) {
        List<DefaultVarianceEntry> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
