package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive attestation slots. Empty fields match all. */
public record AdaptiveAttestationSlotQuery(String locale, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(AdaptiveAttestationSlot item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveAttestationSlot> apply(List<AdaptiveAttestationSlot> items) {
        List<AdaptiveAttestationSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
