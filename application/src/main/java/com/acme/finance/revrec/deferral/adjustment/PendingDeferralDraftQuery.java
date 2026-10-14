package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending deferral drafts. Empty fields match all. */
public record PendingDeferralDraftQuery(String label, double minRate, List<String> statuses, int limit) {
    public boolean matches(PendingDeferralDraft item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingDeferralDraft> apply(List<PendingDeferralDraft> items) {
        List<PendingDeferralDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
