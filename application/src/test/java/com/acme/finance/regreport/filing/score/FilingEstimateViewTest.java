package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingEstimate item = FilingEstimates.newFilingEstimate("code-335", "title-587");
        FilingEstimateView view = FilingEstimateViews.toFilingEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingEstimateViews.toFilingEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
