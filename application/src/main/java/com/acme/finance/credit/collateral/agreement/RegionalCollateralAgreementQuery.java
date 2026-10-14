package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional collateral agreements. Empty fields match all. */
public record RegionalCollateralAgreementQuery(String locale, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(RegionalCollateralAgreement item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalCollateralAgreement> apply(List<RegionalCollateralAgreement> items) {
        List<RegionalCollateralAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
