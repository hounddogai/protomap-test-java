package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.List;

public final class ContractReservationRules {
    private ContractReservationRules() {}

    public static ContractReservationValidator defaultContractReservationValidator() {
        return new ContractReservationValidator(
                new ArrayList<>(List.of(
                        new ContractReservationRequiredCodeRule("contract reservation needs this field"),
                        new ContractReservationRevisionRangeRule(16, 255),
                        new ContractReservationCodePrefixRule("Q"),
                        new ContractReservationRegionLengthRule(32))));
    }
}
