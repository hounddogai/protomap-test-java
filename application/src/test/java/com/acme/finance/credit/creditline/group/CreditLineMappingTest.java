package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineMappingTest {
    @Test
    void startsInCreated() {
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("code-529", "title-11");
        assertEquals(CreditLineMappingStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("code-529", "title-11");
        try {
            item.moveTo(CreditLineMappingStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineMappingStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("code-529", "title-11");
        item.setStatus(CreditLineMappingStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineMappingStatus.CREATED), "move");
    }
}
