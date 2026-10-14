package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects approval chain agreements. Empty fields match all. */
public record ApprovalChainAgreementQuery(String locale, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(ApprovalChainAgreement item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<ApprovalChainAgreement> apply(List<ApprovalChainAgreement> items) {
        List<ApprovalChainAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
