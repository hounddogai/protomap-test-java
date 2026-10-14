package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveReceiptNoticeWorkflows {
    private AdaptiveReceiptNoticeWorkflows() {}

    public static AdaptiveReceiptNoticeCoordinator newAdaptiveReceiptNoticeCoordinator(AdaptiveReceiptNoticeStore store, Clock clock) {
        return new AdaptiveReceiptNoticeCoordinator(
                store,
                AdaptiveReceiptNoticeRules.defaultAdaptiveReceiptNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
