package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionMappingRules {
    private CashPositionMappingRules() {}

    public static CashPositionMappingValidator defaultCashPositionMappingValidator() {
        return new CashPositionMappingValidator(
                new ArrayList<>(List.of(
                        new CashPositionMappingRequiredInvoiceRefRule("cash position mapping needs a value"),
                        new CashPositionMappingOwnerIdLengthRule(1000),
                        new CashPositionMappingPrincipalRangeRule(0.0, 5003.1))));
    }
}
