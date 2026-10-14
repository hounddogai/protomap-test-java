package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects covenant exceptions. Empty fields match all. */
public record CovenantExceptionQuery(String title, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(CovenantException item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CovenantException> apply(List<CovenantException> items) {
        List<CovenantException> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
