package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementReservationEngines {
    private BankStatementReservationEngines() {}

    public static BankStatementReservationEngine defaultBankStatementReservationEngine(Registry flags) {
        return new BankStatementReservationEngine(
                new ArrayList<>(List.of(
                        new PercentBankStatementReservationAdjuster(-20.5),
                        new FlaggedBankStatementReservationAdjuster(flags, "bank-statement-reservation-global", 1.3),
                        new BankStatementReservationAttemptsOffsetAdjuster(1.64),
                        new RoundingBankStatementReservationAdjuster(0.5),
                        new CountryBankStatementReservationAdjuster(
                                new HashMap<>(Map.of("central", 0.99, "online", 1.17, "south", 0.83))))),
                new ArrayList<>(),
                1.9,
                69028.2);
    }
}
