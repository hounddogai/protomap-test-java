package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict attestation baselines. Empty fields match all. */
public record StrictAttestationBaselineQuery(String unit, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(StrictAttestationBaseline item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictAttestationBaseline> apply(List<StrictAttestationBaseline> items) {
        List<StrictAttestationBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
