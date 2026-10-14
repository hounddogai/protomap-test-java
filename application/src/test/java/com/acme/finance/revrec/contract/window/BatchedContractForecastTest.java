package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedContractForecastTest {
    @Test
    void startsInProposed() {
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("code-389", "name-740");
        assertEquals(BatchedContractForecastStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("code-389", "name-740");
        try {
            item.moveTo(BatchedContractForecastStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedContractForecastStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("code-389", "name-740");
        item.setStatus(BatchedContractForecastStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedContractForecastStatus.PROPOSED), "move");
    }
}
