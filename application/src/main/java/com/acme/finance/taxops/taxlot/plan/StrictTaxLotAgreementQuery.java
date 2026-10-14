package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict tax lot agreements. Empty fields match all. */
public record StrictTaxLotAgreementQuery(String locale, int minRetries, List<String> statuses, int limit) {
    public boolean matches(StrictTaxLotAgreement item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictTaxLotAgreement> apply(List<StrictTaxLotAgreement> items) {
        List<StrictTaxLotAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
