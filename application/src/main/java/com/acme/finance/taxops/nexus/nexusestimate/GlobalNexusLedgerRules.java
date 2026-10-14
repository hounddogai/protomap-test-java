package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;

public final class GlobalNexusLedgerRules {
    private GlobalNexusLedgerRules() {}

    public static GlobalNexusLedgerValidator defaultGlobalNexusLedgerValidator() {
        return new GlobalNexusLedgerValidator(
                new ArrayList<>(List.of(
                        new GlobalNexusLedgerAllowedCodeRule(new ArrayList<>()),
                        new GlobalNexusLedgerCodePrefixRule("REF"),
                        new GlobalNexusLedgerRequiredCostCenterRule("global nexus ledger needs this field"),
                        new GlobalNexusLedgerTitleLengthRule(86400))));
    }
}
