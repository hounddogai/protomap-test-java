package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralBaselineRequiredChannelRule(String message) implements BatchedCollateralBaselineRule {
    @Override
    public List<String> check(BatchedCollateralBaseline item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
