package com.acme.finance.spendctl.vendorspend.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedVendorSpendSummaryTest {
    @Test
    void startsInOpen() {
        CappedVendorSpendSummary item = CappedVendorSpendSummaries.newCappedVendorSpendSummary("code-711", "name-754");
        assertEquals(CappedVendorSpendSummaryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CappedVendorSpendSummary item = CappedVendorSpendSummaries.newCappedVendorSpendSummary("code-711", "name-754");
        try {
            item.moveTo(CappedVendorSpendSummaryStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedVendorSpendSummaryStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedVendorSpendSummary item = CappedVendorSpendSummaries.newCappedVendorSpendSummary("code-711", "name-754");
        item.setStatus(CappedVendorSpendSummaryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedVendorSpendSummaryStatus.OPEN), "move");
    }
}
