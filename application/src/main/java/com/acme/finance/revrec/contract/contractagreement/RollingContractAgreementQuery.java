package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling contract agreements. Empty fields match all. */
public record RollingContractAgreementQuery(String segment, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(RollingContractAgreement item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingContractAgreement> apply(List<RollingContractAgreement> items) {
        List<RollingContractAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
