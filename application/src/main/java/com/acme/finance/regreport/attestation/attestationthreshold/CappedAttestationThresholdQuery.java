package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped attestation thresholds. Empty fields match all. */
public record CappedAttestationThresholdQuery(String region, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(CappedAttestationThreshold item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedAttestationThreshold> apply(List<CappedAttestationThreshold> items) {
        List<CappedAttestationThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
