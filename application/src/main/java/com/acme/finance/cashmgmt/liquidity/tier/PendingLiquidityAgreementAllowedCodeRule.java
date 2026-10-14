package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingLiquidityAgreementAllowedCodeRule(List<String> allowed) implements PendingLiquidityAgreementRule {
    @Override
    public List<String> check(PendingLiquidityAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
