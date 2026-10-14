package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback withholding exceptions. Empty fields match all. */
public record FallbackWithholdingExceptionQuery(String name, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(FallbackWithholdingException item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackWithholdingException> apply(List<FallbackWithholdingException> items) {
        List<FallbackWithholdingException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
