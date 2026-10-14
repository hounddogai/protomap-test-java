package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped bank statement drafts. Empty fields match all. */
public record CappedBankStatementDraftQuery(String region, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(CappedBankStatementDraft item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedBankStatementDraft> apply(List<CappedBankStatementDraft> items) {
        List<CappedBankStatementDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
