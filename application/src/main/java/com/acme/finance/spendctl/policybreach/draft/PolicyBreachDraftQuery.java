package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects policy breach drafts. Empty fields match all. */
public record PolicyBreachDraftQuery(String unit, int minRevision, List<String> statuses, int limit) {
    public boolean matches(PolicyBreachDraft item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PolicyBreachDraft> apply(List<PolicyBreachDraft> items) {
        List<PolicyBreachDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
