package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional statutory return targets. Empty fields match all. */
public record RegionalStatutoryReturnTargetQuery(String country, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(RegionalStatutoryReturnTarget item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalStatutoryReturnTarget> apply(List<RegionalStatutoryReturnTarget> items) {
        List<RegionalStatutoryReturnTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
