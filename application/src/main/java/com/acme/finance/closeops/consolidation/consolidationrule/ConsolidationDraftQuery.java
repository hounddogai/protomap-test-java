package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects consolidation drafts. Empty fields match all. */
public record ConsolidationDraftQuery(String label, double minRate, List<String> statuses, int limit) {
    public boolean matches(ConsolidationDraft item) {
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

    public List<ConsolidationDraft> apply(List<ConsolidationDraft> items) {
        List<ConsolidationDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
