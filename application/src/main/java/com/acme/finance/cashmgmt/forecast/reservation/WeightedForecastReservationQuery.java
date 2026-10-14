package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted forecast reservations. Empty fields match all. */
public record WeightedForecastReservationQuery(
        String channel,
        int minDurationMinutes,
        List<String> statuses,
        int limit) {
    public boolean matches(WeightedForecastReservation item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedForecastReservation> apply(List<WeightedForecastReservation> items) {
        List<WeightedForecastReservation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
