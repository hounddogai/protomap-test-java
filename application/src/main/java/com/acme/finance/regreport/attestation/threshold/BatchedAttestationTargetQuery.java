package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched attestation targets. Empty fields match all. */
public record BatchedAttestationTargetQuery(String label, int minVersion, List<String> statuses, int limit) {
    public boolean matches(BatchedAttestationTarget item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedAttestationTarget> apply(List<BatchedAttestationTarget> items) {
        List<BatchedAttestationTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
