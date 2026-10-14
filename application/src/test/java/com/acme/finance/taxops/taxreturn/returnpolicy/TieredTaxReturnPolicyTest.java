package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredTaxReturnPolicyTest {
    @Test
    void startsInOpen() {
        TieredTaxReturnPolicy item = TieredTaxReturnPolicies.newTieredTaxReturnPolicy("code-920", "label-272");
        assertEquals(TieredTaxReturnPolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        TieredTaxReturnPolicy item = TieredTaxReturnPolicies.newTieredTaxReturnPolicy("code-920", "label-272");
        try {
            item.moveTo(TieredTaxReturnPolicyStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredTaxReturnPolicyStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredTaxReturnPolicy item = TieredTaxReturnPolicies.newTieredTaxReturnPolicy("code-920", "label-272");
        item.setStatus(TieredTaxReturnPolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredTaxReturnPolicyStatus.OPEN), "move");
    }
}
