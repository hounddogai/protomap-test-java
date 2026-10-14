package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CashPositionWindowEngines {
    private CashPositionWindowEngines() {}

    public static CashPositionWindowEngine defaultCashPositionWindowEngine(Registry flags) {
        return new CashPositionWindowEngine(
                new ArrayList<>(List.of(
                        new FlaggedCashPositionWindowAdjuster(flags, "cash-position-window-rolling", -4.0),
                        new TieredCashPositionWindowAdjuster(
                                new ArrayList<>(List.of(3799.0, 4141.0, 4157.0)),
                                new ArrayList<>(List.of(0.96, 0.88, 0.89))),
                        new CapCashPositionWindowAdjuster(41828.0),
                        new NameCashPositionWindowAdjuster(new HashMap<>(Map.of("central", 0.97))),
                        new RoundingCashPositionWindowAdjuster(0.25))),
                new ArrayList<>(),
                2.1,
                96038.9);
    }
}
