package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled bank statement claims. Empty fields match all. */
public record ScheduledBankStatementClaimQuery(
        String country,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(ScheduledBankStatementClaim item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<ScheduledBankStatementClaim> apply(List<ScheduledBankStatementClaim> items) {
        List<ScheduledBankStatementClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
