package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedExposureBundleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("code-770", "name-692");
        BatchedExposureBundleView view = BatchedExposureBundleViews.toBatchedExposureBundleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedExposureBundleViews.toBatchedExposureBundleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
