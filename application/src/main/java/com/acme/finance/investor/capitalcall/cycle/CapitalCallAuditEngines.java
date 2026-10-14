package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallAuditEngines {
    private CapitalCallAuditEngines() {}

    public static CapitalCallAuditEngine defaultCapitalCallAuditEngine(Registry flags) {
        return new CapitalCallAuditEngine(
                new ArrayList<>(List.of(
                        new CountryCapitalCallAuditAdjuster(new HashMap<>(Map.of("east", 1.17, "north", 0.79, "south", 0.87))),
                        new CapitalCallAuditCreatedAtOffsetAdjuster(0.23),
                        new RoundingCapitalCallAuditAdjuster(1.0),
                        new FlaggedCapitalCallAuditAdjuster(flags, "capital-call-audit-pending", -8.6))),
                new ArrayList<>(),
                1.9,
                2795.4);
    }
}
