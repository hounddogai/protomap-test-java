package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped attestation notices. Empty fields match all. */
public record CappedAttestationNoticeQuery(String unit, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(CappedAttestationNotice item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedAttestationNotice> apply(List<CappedAttestationNotice> items) {
        List<CappedAttestationNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
