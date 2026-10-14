package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("code-384", "title-569");
        SubmissionRollupView view = SubmissionRollupViews.toSubmissionRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionRollupViews.toSubmissionRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
