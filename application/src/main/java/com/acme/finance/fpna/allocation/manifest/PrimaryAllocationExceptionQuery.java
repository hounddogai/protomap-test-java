package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary allocation exceptions. Empty fields match all. */
public record PrimaryAllocationExceptionQuery(String source, double minAmount, List<String> statuses, int limit) {
    public boolean matches(PrimaryAllocationException item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryAllocationException> apply(List<PrimaryAllocationException> items) {
        List<PrimaryAllocationException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
