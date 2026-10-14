package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending tax lot reviews. Empty fields match all. */
public record PendingTaxLotReviewQuery(String channel, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(PendingTaxLotReview item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingTaxLotReview> apply(List<PendingTaxLotReview> items) {
        List<PendingTaxLotReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
