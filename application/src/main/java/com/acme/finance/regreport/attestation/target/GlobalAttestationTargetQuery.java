package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global attestation targets. Empty fields match all. */
public record GlobalAttestationTargetQuery(String channel, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(GlobalAttestationTarget item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalAttestationTarget> apply(List<GlobalAttestationTarget> items) {
        List<GlobalAttestationTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
