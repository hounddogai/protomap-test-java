package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback validation drafts. Empty fields match all. */
public record FallbackValidationDraftQuery(String label, double minScore, List<String> statuses, int limit) {
    public boolean matches(FallbackValidationDraft item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackValidationDraft> apply(List<FallbackValidationDraft> items) {
        List<FallbackValidationDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
