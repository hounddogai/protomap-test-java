package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted payment schedule checkpoints. Empty fields match all. */
public record WeightedPaymentScheduleCheckpointQuery(
        String channel,
        double minMargin,
        List<String> statuses,
        int limit) {
    public boolean matches(WeightedPaymentScheduleCheckpoint item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedPaymentScheduleCheckpoint> apply(List<WeightedPaymentScheduleCheckpoint> items) {
        List<WeightedPaymentScheduleCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
