package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotAgreementEngines {
    private TaxLotAgreementEngines() {}

    public static TaxLotAgreementEngine defaultTaxLotAgreementEngine(Registry flags) {
        return new TaxLotAgreementEngine(
                new ArrayList<>(List.of(
                        new LabelTaxLotAgreementAdjuster(new HashMap<>(Map.of("central", 1.22))),
                        new MinimumTaxLotAgreementAdjuster(28.5),
                        new CapTaxLotAgreementAdjuster(49284.0),
                        new FlaggedTaxLotAgreementAdjuster(flags, "tax-lot-agreement-tiered", 2.7))),
                new ArrayList<>(),
                0.7,
                57385.0);
    }
}
