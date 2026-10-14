package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionException item = SubmissionExceptions.newSubmissionException("code-577", "title-6");
        SubmissionExceptionView view = SubmissionExceptionViews.toSubmissionExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionExceptionViews.toSubmissionExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
