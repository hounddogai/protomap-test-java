package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingReceiptAllocationWorkflows {
    private PendingReceiptAllocationWorkflows() {}

    public static PendingReceiptAllocationCoordinator newPendingReceiptAllocationCoordinator(PendingReceiptAllocationStore store, Clock clock) {
        return new PendingReceiptAllocationCoordinator(
                store,
                PendingReceiptAllocationRules.defaultPendingReceiptAllocationValidator(),
                clock,
                new ArrayList<>(),
                PendingReceiptAllocationEngines.defaultPendingReceiptAllocationEngine());
    }
}
