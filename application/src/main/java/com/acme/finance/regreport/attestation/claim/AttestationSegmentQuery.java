package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects attestation segments. Empty fields match all. */
public record AttestationSegmentQuery(String channel, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(AttestationSegment item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AttestationSegment> apply(List<AttestationSegment> items) {
        List<AttestationSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
