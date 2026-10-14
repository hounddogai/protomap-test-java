package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedVarianceProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedVarianceProfile item = BatchedVarianceProfiles.newBatchedVarianceProfile("code-356", "title-328");
        BatchedVarianceProfileView view = BatchedVarianceProfileViews.toBatchedVarianceProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedVarianceProfileViews.toBatchedVarianceProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
