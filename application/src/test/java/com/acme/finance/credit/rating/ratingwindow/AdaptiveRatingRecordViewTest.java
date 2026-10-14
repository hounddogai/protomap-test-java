package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveRatingRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveRatingRecord item = AdaptiveRatingRecords.newAdaptiveRatingRecord("code-671", "name-96");
        AdaptiveRatingRecordView view = AdaptiveRatingRecordViews.toAdaptiveRatingRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveRatingRecordViews.toAdaptiveRatingRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
