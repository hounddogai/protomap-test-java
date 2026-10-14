package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled receipt agreements. Empty fields match all. */
public record ScheduledReceiptAgreementQuery(String name, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(ScheduledReceiptAgreement item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledReceiptAgreement> apply(List<ScheduledReceiptAgreement> items) {
        List<ScheduledReceiptAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
