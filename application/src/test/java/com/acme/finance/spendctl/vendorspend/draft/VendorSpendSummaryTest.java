package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendSummaryTest {
    @Test
    void startsInDraft() {
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("code-651", "name-571");
        assertEquals(VendorSpendSummaryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("code-651", "name-571");
        try {
            item.moveTo(VendorSpendSummaryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendSummaryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("code-651", "name-571");
        item.setStatus(VendorSpendSummaryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendSummaryStatus.DRAFT), "move");
    }
}
