package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive bank statement claims. Empty fields match all. */
public record AdaptiveBankStatementClaimQuery(String title, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveBankStatementClaim item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveBankStatementClaim> apply(List<AdaptiveBankStatementClaim> items) {
        List<AdaptiveBankStatementClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
