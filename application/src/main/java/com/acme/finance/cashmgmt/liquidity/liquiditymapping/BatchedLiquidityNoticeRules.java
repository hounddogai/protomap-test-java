package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.ArrayList;
import java.util.List;

public final class BatchedLiquidityNoticeRules {
    private BatchedLiquidityNoticeRules() {}

    public static BatchedLiquidityNoticeValidator defaultBatchedLiquidityNoticeValidator() {
        return new BatchedLiquidityNoticeValidator(
                new ArrayList<>(List.of(
                        new BatchedLiquidityNoticeRequiredChannelRule("batched liquidity notice needs a value"),
                        new BatchedLiquidityNoticePinnedGuardRule(0.8),
                        new BatchedLiquidityNoticeAllowedCodeRule(new ArrayList<>()))));
    }
}
