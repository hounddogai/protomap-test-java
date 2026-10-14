package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped driver agreements. Empty fields match all. */
public record CappedDriverAgreementQuery(String segment, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(CappedDriverAgreement item) {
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

    public List<CappedDriverAgreement> apply(List<CappedDriverAgreement> items) {
        List<CappedDriverAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
