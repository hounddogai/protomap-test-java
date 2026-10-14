package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global provision baselines. Empty fields match all. */
public record GlobalProvisionBaselineQuery(String locale, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(GlobalProvisionBaseline item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalProvisionBaseline> apply(List<GlobalProvisionBaseline> items) {
        List<GlobalProvisionBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
