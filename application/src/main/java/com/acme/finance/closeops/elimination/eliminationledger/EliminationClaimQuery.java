package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects elimination claims. Empty fields match all. */
public record EliminationClaimQuery(String locale, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(EliminationClaim item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<EliminationClaim> apply(List<EliminationClaim> items) {
        List<EliminationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
