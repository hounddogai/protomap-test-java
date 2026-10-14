package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched payment schedule manifests. Empty fields match all. */
public record BatchedPaymentScheduleManifestQuery(String segment, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(BatchedPaymentScheduleManifest item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedPaymentScheduleManifest> apply(List<BatchedPaymentScheduleManifest> items) {
        List<BatchedPaymentScheduleManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
