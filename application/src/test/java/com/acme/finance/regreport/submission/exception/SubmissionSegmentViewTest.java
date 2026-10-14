package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("code-685", "name-391");
        SubmissionSegmentView view = SubmissionSegmentViews.toSubmissionSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionSegmentViews.toSubmissionSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
