package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary payment schedule rollups. Empty fields match all. */
public record PrimaryPaymentScheduleRollupQuery(
        String source,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(PrimaryPaymentScheduleRollup item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryPaymentScheduleRollup> apply(List<PrimaryPaymentScheduleRollup> items) {
        List<PrimaryPaymentScheduleRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
