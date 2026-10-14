package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling provision agreements. Empty fields match all. */
public record RollingProvisionAgreementQuery(String region, double minBudget, List<String> statuses, int limit) {
    public boolean matches(RollingProvisionAgreement item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getBudget() < minBudget) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingProvisionAgreement> apply(List<RollingProvisionAgreement> items) {
        List<RollingProvisionAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
