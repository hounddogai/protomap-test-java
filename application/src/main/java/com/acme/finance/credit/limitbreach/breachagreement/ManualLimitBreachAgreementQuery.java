package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual limit breach agreements. Empty fields match all. */
public record ManualLimitBreachAgreementQuery(String locale, int minRevision, List<String> statuses, int limit) {
    public boolean matches(ManualLimitBreachAgreement item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualLimitBreachAgreement> apply(List<ManualLimitBreachAgreement> items) {
        List<ManualLimitBreachAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
