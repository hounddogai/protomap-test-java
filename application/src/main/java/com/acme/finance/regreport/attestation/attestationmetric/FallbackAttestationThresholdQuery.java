package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback attestation thresholds. Empty fields match all. */
public record FallbackAttestationThresholdQuery(
        String source,
        int minDurationMinutes,
        List<String> statuses,
        int limit) {
    public boolean matches(FallbackAttestationThreshold item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackAttestationThreshold> apply(List<FallbackAttestationThreshold> items) {
        List<FallbackAttestationThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
