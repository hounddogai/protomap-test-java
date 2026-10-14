package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual lease exceptions. Empty fields match all. */
public record ManualLeaseExceptionQuery(String title, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(ManualLeaseException item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualLeaseException> apply(List<ManualLeaseException> items) {
        List<ManualLeaseException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
