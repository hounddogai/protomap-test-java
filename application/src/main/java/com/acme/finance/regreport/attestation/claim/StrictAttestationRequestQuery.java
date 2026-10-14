package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict attestation requests. Empty fields match all. */
public record StrictAttestationRequestQuery(String country, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(StrictAttestationRequest item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictAttestationRequest> apply(List<StrictAttestationRequest> items) {
        List<StrictAttestationRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
