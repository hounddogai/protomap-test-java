package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped provision exceptions. Empty fields match all. */
public record CappedProvisionExceptionQuery(String segment, double minBudget, List<String> statuses, int limit) {
    public boolean matches(CappedProvisionException item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedProvisionException> apply(List<CappedProvisionException> items) {
        List<CappedProvisionException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
