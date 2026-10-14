package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.List;

public final class BatchedContractProfileRules {
    private BatchedContractProfileRules() {}

    public static BatchedContractProfileValidator defaultBatchedContractProfileValidator() {
        return new BatchedContractProfileValidator(
                new ArrayList<>(List.of(
                        new BatchedContractProfileMaximumRangeRule(5.6, 3784.5),
                        new BatchedContractProfileRequiredChannelRule("batched contract profile needs a value"),
                        new BatchedContractProfileDiscountRangeRule(2.5, 2757.6),
                        new BatchedContractProfileChannelLengthRule(80),
                        new BatchedContractProfileCodePrefixRule("OPS"))));
    }
}
