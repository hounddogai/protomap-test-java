package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects renewal adjustments. Empty fields match all. */
public record RenewalAdjustmentQuery(String country, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(RenewalAdjustment item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RenewalAdjustment> apply(List<RenewalAdjustment> items) {
        List<RenewalAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
