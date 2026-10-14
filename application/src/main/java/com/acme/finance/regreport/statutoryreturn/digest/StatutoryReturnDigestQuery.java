package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return digests. Empty fields match all. */
public record StatutoryReturnDigestQuery(String country, int minSequence, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnDigest item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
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

    public List<StatutoryReturnDigest> apply(List<StatutoryReturnDigest> items) {
        List<StatutoryReturnDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
