package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveSubmissionDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveSubmissionDraft item = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft("code-480", "name-184");
        AdaptiveSubmissionDraftView view = AdaptiveSubmissionDraftViews.toAdaptiveSubmissionDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveSubmissionDraftViews.toAdaptiveSubmissionDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
