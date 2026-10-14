package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy attestation preferences. Empty fields match all. */
public record LegacyAttestationPreferenceQuery(String label, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(LegacyAttestationPreference item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyAttestationPreference> apply(List<LegacyAttestationPreference> items) {
        List<LegacyAttestationPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
