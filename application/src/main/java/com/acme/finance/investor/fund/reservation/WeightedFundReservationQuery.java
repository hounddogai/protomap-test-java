package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted fund reservations. Empty fields match all. */
public record WeightedFundReservationQuery(String title, double minCost, List<String> statuses, int limit) {
    public boolean matches(WeightedFundReservation item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCost() < minCost) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedFundReservation> apply(List<WeightedFundReservation> items) {
        List<WeightedFundReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
