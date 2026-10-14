package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback reconciliation drafts. Empty fields match all. */
public record FallbackReconciliationDraftQuery(String country, int minWindowDays, List<String> statuses, int limit) {
    public boolean matches(FallbackReconciliationDraft item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<FallbackReconciliationDraft> apply(List<FallbackReconciliationDraft> items) {
        List<FallbackReconciliationDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
