package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual capital call agreements. Empty fields match all. */
public record ManualCapitalCallAgreementQuery(String label, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(ManualCapitalCallAgreement item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualCapitalCallAgreement> apply(List<ManualCapitalCallAgreement> items) {
        List<ManualCapitalCallAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
