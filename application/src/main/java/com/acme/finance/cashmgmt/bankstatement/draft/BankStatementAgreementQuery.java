package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects bank statement agreements. Empty fields match all. */
public record BankStatementAgreementQuery(String category, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(BankStatementAgreement item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BankStatementAgreement> apply(List<BankStatementAgreement> items) {
        List<BankStatementAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
