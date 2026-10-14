package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientLimitBreachEstimateAllowedGlAccountRule(
        List<String> allowed) implements LenientLimitBreachEstimateRule {
    @Override
    public List<String> check(LenientLimitBreachEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is below minimum", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
