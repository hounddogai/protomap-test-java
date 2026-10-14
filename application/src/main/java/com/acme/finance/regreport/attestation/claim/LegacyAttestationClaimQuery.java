package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy attestation claims. Empty fields match all. */
public record LegacyAttestationClaimQuery(String label, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(LegacyAttestationClaim item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyAttestationClaim> apply(List<LegacyAttestationClaim> items) {
        List<LegacyAttestationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
