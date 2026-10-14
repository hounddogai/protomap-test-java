package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default bank statement drafts. Empty fields match all. */
public record DefaultBankStatementDraftQuery(String name, double minRate, List<String> statuses, int limit) {
    public boolean matches(DefaultBankStatementDraft item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultBankStatementDraft> apply(List<DefaultBankStatementDraft> items) {
        List<DefaultBankStatementDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
