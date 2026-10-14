package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary tax return profiles. Empty fields match all. */
public record PrimaryTaxReturnProfileQuery(String category, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(PrimaryTaxReturnProfile item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<PrimaryTaxReturnProfile> apply(List<PrimaryTaxReturnProfile> items) {
        List<PrimaryTaxReturnProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
