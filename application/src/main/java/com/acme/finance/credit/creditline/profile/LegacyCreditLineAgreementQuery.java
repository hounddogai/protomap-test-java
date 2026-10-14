package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy credit line agreements. Empty fields match all. */
public record LegacyCreditLineAgreementQuery(String title, double minRatio, List<String> statuses, int limit) {
    public boolean matches(LegacyCreditLineAgreement item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyCreditLineAgreement> apply(List<LegacyCreditLineAgreement> items) {
        List<LegacyCreditLineAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
