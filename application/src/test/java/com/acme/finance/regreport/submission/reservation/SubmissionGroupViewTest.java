package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SubmissionGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("code-12", "name-908");
        SubmissionGroupView view = SubmissionGroupViews.toSubmissionGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SubmissionGroupViews.toSubmissionGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
