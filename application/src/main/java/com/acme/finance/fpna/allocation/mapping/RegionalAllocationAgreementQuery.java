package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects regional allocation agreements. Empty fields match all. */
public record RegionalAllocationAgreementQuery(String source, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(RegionalAllocationAgreement item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RegionalAllocationAgreement> apply(List<RegionalAllocationAgreement> items) {
        List<RegionalAllocationAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
