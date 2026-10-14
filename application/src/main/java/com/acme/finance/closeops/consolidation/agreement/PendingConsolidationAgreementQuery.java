package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending consolidation agreements. Empty fields match all. */
public record PendingConsolidationAgreementQuery(
        String title,
        int minDurationMinutes,
        List<String> statuses,
        int limit) {
    public boolean matches(PendingConsolidationAgreement item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<PendingConsolidationAgreement> apply(List<PendingConsolidationAgreement> items) {
        List<PendingConsolidationAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
