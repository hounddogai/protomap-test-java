package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual receipt agreements. Empty fields match all. */
public record ManualReceiptAgreementQuery(String locale, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(ManualReceiptAgreement item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualReceiptAgreement> apply(List<ManualReceiptAgreement> items) {
        List<ManualReceiptAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
