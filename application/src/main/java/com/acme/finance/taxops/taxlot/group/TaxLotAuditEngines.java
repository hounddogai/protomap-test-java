package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotAuditEngines {
    private TaxLotAuditEngines() {}

    public static TaxLotAuditEngine defaultTaxLotAuditEngine(Registry flags) {
        return new TaxLotAuditEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxLotAuditAdjuster(1.0),
                        new FlaggedTaxLotAuditAdjuster(flags, "tax-lot-audit-scheduled", 8.2),
                        new TieredTaxLotAuditAdjuster(
                                new ArrayList<>(List.of(3289.0, 4063.0, 9069.0)),
                                new ArrayList<>(List.of(0.94, 1.04, 1.0))))),
                new ArrayList<>(),
                0.3,
                4485.1);
    }
}
