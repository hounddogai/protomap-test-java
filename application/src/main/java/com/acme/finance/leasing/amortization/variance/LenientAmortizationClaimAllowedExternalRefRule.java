package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientAmortizationClaimAllowedExternalRefRule(
        List<String> allowed) implements LenientAmortizationClaimRule {
    @Override
    public List<String> check(LenientAmortizationClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is above maximum", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
