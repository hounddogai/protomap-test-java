package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedStandalonePricePreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedStandalonePricePreference item = BatchedStandalonePricePreferences.newBatchedStandalonePricePreference("code-295", "label-995");
        BatchedStandalonePricePreferenceView view = BatchedStandalonePricePreferenceViews.toBatchedStandalonePricePreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedStandalonePricePreferenceViews.toBatchedStandalonePricePreferenceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
