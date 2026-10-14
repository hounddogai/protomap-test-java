package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCashPositionTemplateTest {
    @Test
    void startsInProposed() {
        SeasonalCashPositionTemplate item = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate("code-157", "label-160");
        assertEquals(SeasonalCashPositionTemplateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        SeasonalCashPositionTemplate item = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate("code-157", "label-160");
        try {
            item.moveTo(SeasonalCashPositionTemplateStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCashPositionTemplateStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalCashPositionTemplate item = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate("code-157", "label-160");
        item.setStatus(SeasonalCashPositionTemplateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCashPositionTemplateStatus.PROPOSED), "move");
    }
}
