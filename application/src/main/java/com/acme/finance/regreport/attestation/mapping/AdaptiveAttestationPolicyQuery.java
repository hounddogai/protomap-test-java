package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive attestation policies. Empty fields match all. */
public record AdaptiveAttestationPolicyQuery(String segment, int minSequence, List<String> statuses, int limit) {
    public boolean matches(AdaptiveAttestationPolicy item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveAttestationPolicy> apply(List<AdaptiveAttestationPolicy> items) {
        List<AdaptiveAttestationPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
