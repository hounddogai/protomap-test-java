package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveCollateralClaimAllowedTitleRule(List<String> allowed) implements AdaptiveCollateralClaimRule {
    @Override
    public List<String> check(AdaptiveCollateralClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is not allowed", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
