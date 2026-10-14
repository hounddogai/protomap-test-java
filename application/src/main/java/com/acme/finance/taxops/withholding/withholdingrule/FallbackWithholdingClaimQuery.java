package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback withholding claims. Empty fields match all. */
public record FallbackWithholdingClaimQuery(String segment, int minRetries, List<String> statuses, int limit) {
    public boolean matches(FallbackWithholdingClaim item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackWithholdingClaim> apply(List<FallbackWithholdingClaim> items) {
        List<FallbackWithholdingClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
