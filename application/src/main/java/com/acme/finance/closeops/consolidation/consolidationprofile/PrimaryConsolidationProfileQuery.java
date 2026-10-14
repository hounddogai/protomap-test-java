package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary consolidation profiles. Empty fields match all. */
public record PrimaryConsolidationProfileQuery(String country, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(PrimaryConsolidationProfile item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryConsolidationProfile> apply(List<PrimaryConsolidationProfile> items) {
        List<PrimaryConsolidationProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
