package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusLedgerRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        GlobalNexusLedgerRequiredCostCenterRule rule = new GlobalNexusLedgerRequiredCostCenterRule("global nexus ledger needs an entry");
        GlobalNexusLedger item = GlobalNexusLedgers.newGlobalNexusLedger("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
