package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedContractAgreementEngines {
    private BatchedContractAgreementEngines() {}

    public static BatchedContractAgreementEngine defaultBatchedContractAgreementEngine(Registry flags) {
        return new BatchedContractAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedContractAgreementAdjuster(flags, "batched-contract-agreement-batched", -3.6),
                        new TieredBatchedContractAgreementAdjuster(
                                new ArrayList<>(List.of(1712.0, 6519.0, 7705.0)),
                                new ArrayList<>(List.of(0.89, 0.9, 1.2))),
                        new BatchedContractAgreementScoreOffsetAdjuster(0.63),
                        new PercentBatchedContractAgreementAdjuster(15.0),
                        new MinimumBatchedContractAgreementAdjuster(8.7),
                        new RoundingBatchedContractAgreementAdjuster(0.1))),
                new ArrayList<>(),
                3.0,
                81471.0);
    }
}
