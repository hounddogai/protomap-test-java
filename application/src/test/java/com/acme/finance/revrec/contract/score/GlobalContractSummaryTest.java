package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalContractSummaryTest {
    @Test
    void startsInNew() {
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("code-748", "label-27");
        assertEquals(GlobalContractSummaryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("code-748", "label-27");
        try {
            item.moveTo(GlobalContractSummaryStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalContractSummaryStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("code-748", "label-27");
        item.setStatus(GlobalContractSummaryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalContractSummaryStatus.NEW), "move");
    }
}
