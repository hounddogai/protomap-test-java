package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped spend limit reservations. Empty fields match all. */
public record CappedSpendLimitReservationQuery(String region, double minRatio, List<String> statuses, int limit) {
    public boolean matches(CappedSpendLimitReservation item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedSpendLimitReservation> apply(List<CappedSpendLimitReservation> items) {
        List<CappedSpendLimitReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
