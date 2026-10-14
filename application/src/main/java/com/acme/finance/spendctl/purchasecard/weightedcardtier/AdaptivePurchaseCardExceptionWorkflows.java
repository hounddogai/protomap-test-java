package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptivePurchaseCardExceptionWorkflows {
    private AdaptivePurchaseCardExceptionWorkflows() {}

    public static AdaptivePurchaseCardExceptionService newAdaptivePurchaseCardExceptionService(AdaptivePurchaseCardExceptionStore store, Clock clock) {
        return new AdaptivePurchaseCardExceptionService(
                store,
                AdaptivePurchaseCardExceptionRules.defaultAdaptivePurchaseCardExceptionValidator(),
                clock,
                new ArrayList<>(),
                AdaptivePurchaseCardExceptionEngines.defaultAdaptivePurchaseCardExceptionEngine());
    }
}
