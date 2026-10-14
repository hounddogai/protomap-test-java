package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending performance obligation agreements. Empty fields match all. */
public record PendingPerformanceObligationAgreementQuery(
        String source,
        int minWindowDays,
        List<String> statuses,
        int limit) {
    public boolean matches(PendingPerformanceObligationAgreement item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getWindowDays() < minWindowDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingPerformanceObligationAgreement> apply(List<PendingPerformanceObligationAgreement> items) {
        List<PendingPerformanceObligationAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
