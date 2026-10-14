package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingAccrualClaimAllowedCountryRule(List<String> allowed) implements RollingAccrualClaimRule {
    @Override
    public List<String> check(RollingAccrualClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is above maximum", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
