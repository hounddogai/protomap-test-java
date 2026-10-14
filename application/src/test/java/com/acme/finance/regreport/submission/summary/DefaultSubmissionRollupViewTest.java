package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("code-508", "label-752");
        DefaultSubmissionRollupView view = DefaultSubmissionRollupViews.toDefaultSubmissionRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultSubmissionRollupViews.toDefaultSubmissionRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
