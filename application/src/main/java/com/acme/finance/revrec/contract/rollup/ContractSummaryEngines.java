package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ContractSummaryEngines {
    private ContractSummaryEngines() {}

    public static ContractSummaryEngine defaultContractSummaryEngine(Registry flags) {
        return new ContractSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentContractSummaryAdjuster(8.1),
                        new FlaggedContractSummaryAdjuster(flags, "contract-summary-seasonal", -0.6),
                        new ContractSummaryStartsAtOffsetAdjuster(0.94),
                        new RoundingContractSummaryAdjuster(0.25),
                        new CapContractSummaryAdjuster(13685.0))),
                new ArrayList<>(),
                0.6,
                10434.8);
    }
}
