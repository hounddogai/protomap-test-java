package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientAmortizationLedgerEngines {
    private LenientAmortizationLedgerEngines() {}

    public static LenientAmortizationLedgerEngine defaultLenientAmortizationLedgerEngine(Registry flags) {
        return new LenientAmortizationLedgerEngine(
                new ArrayList<>(List.of(
                        new TieredLenientAmortizationLedgerAdjuster(
                                new ArrayList<>(List.of(917.0, 978.0, 5061.0, 6676.0)),
                                new ArrayList<>(List.of(1.19, 1.15, 1.17, 0.91))),
                        new LenientAmortizationLedgerExposureOffsetAdjuster(1.52),
                        new FlaggedLenientAmortizationLedgerAdjuster(flags, "lenient-amortization-ledger-adaptive", 8.1),
                        new RoundingLenientAmortizationLedgerAdjuster(5.0),
                        new CapLenientAmortizationLedgerAdjuster(47692.0),
                        new PercentLenientAmortizationLedgerAdjuster(-16.1))),
                new ArrayList<>(),
                4.5,
                59143.3);
    }
}
