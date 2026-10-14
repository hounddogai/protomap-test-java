package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default attestation claims. Empty fields match all. */
public record DefaultAttestationClaimQuery(String title, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(DefaultAttestationClaim item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultAttestationClaim> apply(List<DefaultAttestationClaim> items) {
        List<DefaultAttestationClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
