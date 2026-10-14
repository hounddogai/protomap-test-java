package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient spend limit forecasts. Empty fields match all. */
public record LenientSpendLimitForecastQuery(String locale, int minSequence, List<String> statuses, int limit) {
    public boolean matches(LenientSpendLimitForecast item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientSpendLimitForecast> apply(List<LenientSpendLimitForecast> items) {
        List<LenientSpendLimitForecast> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
