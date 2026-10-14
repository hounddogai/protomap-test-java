package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects attestation drafts. Empty fields match all. */
public record AttestationDraftQuery(String region, int minLimit, List<String> statuses, int limit) {
    public boolean matches(AttestationDraft item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AttestationDraft> apply(List<AttestationDraft> items) {
        List<AttestationDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
