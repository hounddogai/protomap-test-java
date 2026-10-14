package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default reconciliation agreements. Empty fields match all. */
public record DefaultReconciliationAgreementQuery(
        String category,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(DefaultReconciliationAgreement item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<DefaultReconciliationAgreement> apply(List<DefaultReconciliationAgreement> items) {
        List<DefaultReconciliationAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
