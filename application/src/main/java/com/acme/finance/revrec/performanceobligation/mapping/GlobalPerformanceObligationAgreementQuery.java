package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global performance obligation agreements. Empty fields match all. */
public record GlobalPerformanceObligationAgreementQuery(
        String source,
        int minAttempts,
        List<String> statuses,
        int limit) {
    public boolean matches(GlobalPerformanceObligationAgreement item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalPerformanceObligationAgreement> apply(List<GlobalPerformanceObligationAgreement> items) {
        List<GlobalPerformanceObligationAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
