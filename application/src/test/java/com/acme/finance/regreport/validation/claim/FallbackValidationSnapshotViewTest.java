package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackValidationSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("code-946", "title-928");
        FallbackValidationSnapshotView view = FallbackValidationSnapshotViews.toFallbackValidationSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackValidationSnapshotViews.toFallbackValidationSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
