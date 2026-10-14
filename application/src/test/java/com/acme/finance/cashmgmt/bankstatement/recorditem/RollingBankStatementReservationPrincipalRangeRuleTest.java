package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingBankStatementReservationPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        RollingBankStatementReservationPrincipalRangeRule rule = new RollingBankStatementReservationPrincipalRangeRule(8.1, 1042.6);
        RollingBankStatementReservation item = RollingBankStatementReservations.newRollingBankStatementReservation("x", "y");
        item.setPrincipal(1044.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
