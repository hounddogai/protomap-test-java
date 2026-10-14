package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackSpendLimitDigestAllowedCountryRule(List<String> allowed) implements FallbackSpendLimitDigestRule {
    @Override
    public List<String> check(FallbackSpendLimitDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is unknown", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
