package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyTest {
    @Test
    void startsInProposed() {
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("code-891", "title-224");
        assertEquals(HeadcountPlanPolicyStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("code-891", "title-224");
        try {
            item.moveTo(HeadcountPlanPolicyStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanPolicyStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("code-891", "title-224");
        item.setStatus(HeadcountPlanPolicyStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanPolicyStatus.PROPOSED), "move");
    }
}
