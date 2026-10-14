package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback payment schedule manifests. Empty fields match all. */
public record FallbackPaymentScheduleManifestQuery(
        String label,
        double minInterestRate,
        List<String> statuses,
        int limit) {
    public boolean matches(FallbackPaymentScheduleManifest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackPaymentScheduleManifest> apply(List<FallbackPaymentScheduleManifest> items) {
        List<FallbackPaymentScheduleManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
