package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedContractBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("code-770", "name-738");
        BatchedContractBundleView view = BatchedContractBundleViews.toBatchedContractBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedContractBundleViews.toBatchedContractBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
