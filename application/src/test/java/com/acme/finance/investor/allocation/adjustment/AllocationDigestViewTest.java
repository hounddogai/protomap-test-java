package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationDigest item = AllocationDigests.newAllocationDigest("code-37", "label-826");
        AllocationDigestView view = AllocationDigestViews.toAllocationDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationDigestViews.toAllocationDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
