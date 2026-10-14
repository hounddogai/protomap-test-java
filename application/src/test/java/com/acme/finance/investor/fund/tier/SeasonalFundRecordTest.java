package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFundRecordTest {
    @Test
    void startsInCreated() {
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("code-229", "title-945");
        assertEquals(SeasonalFundRecordStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("code-229", "title-945");
        try {
            item.moveTo(SeasonalFundRecordStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalFundRecordStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("code-229", "title-945");
        item.setStatus(SeasonalFundRecordStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalFundRecordStatus.CREATED), "move");
    }
}
