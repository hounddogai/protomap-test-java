package com.acme.finance.closeops.accrual.slot;

/** One step of the pending accrual manifest calculation. */
public interface PendingAccrualManifestModifier {
    String describe();

    double adjust(PendingAccrualManifest item, double value);
}
