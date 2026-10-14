package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual bank statement drafts. Empty fields match all. */
public record ManualBankStatementDraftQuery(String country, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(ManualBankStatementDraft item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualBankStatementDraft> apply(List<ManualBankStatementDraft> items) {
        List<ManualBankStatementDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
