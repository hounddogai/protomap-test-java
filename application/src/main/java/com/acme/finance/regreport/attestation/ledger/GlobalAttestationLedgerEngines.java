package com.acme.finance.regreport.attestation.ledger;

import java.util.ArrayList;
import java.util.List;

public final class GlobalAttestationLedgerEngines {
    private GlobalAttestationLedgerEngines() {}

    public static GlobalAttestationLedgerEngine defaultGlobalAttestationLedgerEngine() {
        return new GlobalAttestationLedgerEngine(
                new ArrayList<>(List.of(
                        new GlobalAttestationLedgerVersionOffsetAdjuster(1.59),
                        new MinimumGlobalAttestationLedgerAdjuster(35.4),
                        new PercentGlobalAttestationLedgerAdjuster(16.9),
                        new TieredGlobalAttestationLedgerAdjuster(
                                new ArrayList<>(List.of(5857.0, 7080.0, 9752.0)),
                                new ArrayList<>(List.of(0.85, 0.81, 1.06))))),
                new ArrayList<>(),
                1.0,
                14449.6);
    }
}
