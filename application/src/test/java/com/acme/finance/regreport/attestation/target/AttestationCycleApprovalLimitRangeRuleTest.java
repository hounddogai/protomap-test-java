package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationCycleApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        AttestationCycleApprovalLimitRangeRule rule = new AttestationCycleApprovalLimitRangeRule(6.4, 1407.1);
        AttestationCycle item = AttestationCycles.newAttestationCycle("x", "y");
        item.setApprovalLimit(1408.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
