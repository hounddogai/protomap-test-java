package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictValidationScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictValidationScore item = StrictValidationScores.newStrictValidationScore("code-692", "title-761");
        StrictValidationScoreView view = StrictValidationScoreViews.toStrictValidationScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictValidationScoreViews.toStrictValidationScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
