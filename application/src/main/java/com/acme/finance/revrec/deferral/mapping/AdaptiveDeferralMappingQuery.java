package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive deferral mappings. Empty fields match all. */
public record AdaptiveDeferralMappingQuery(String country, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(AdaptiveDeferralMapping item) {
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

    public List<AdaptiveDeferralMapping> apply(List<AdaptiveDeferralMapping> items) {
        List<AdaptiveDeferralMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
