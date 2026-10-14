package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public final class TieredContractQuotaRules {
    private TieredContractQuotaRules() {}

    public static TieredContractQuotaValidator defaultTieredContractQuotaValidator() {
        return new TieredContractQuotaValidator(
                new ArrayList<>(List.of(
                        new TieredContractQuotaRequiredLabelRule("tiered contract quota needs this field"),
                        new TieredContractQuotaPriorityRangeRule(32, 80),
                        new TieredContractQuotaTaxRateRangeRule(3.4, 272.3),
                        new TieredContractQuotaDescriptionLengthRule(3600),
                        new TieredContractQuotaRequiredCodeRule("tiered contract quota needs a value"),
                        new TieredContractQuotaLabelLengthRule(32))));
    }
}
