package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackCollateralEstimateAllowedCodeRule(
        List<String> allowed) implements FallbackCollateralEstimateRule {
    @Override
    public List<String> check(FallbackCollateralEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
