package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingProfile item = FilingProfiles.newFilingProfile("code-977", "title-514");
        FilingProfileView view = FilingProfileViews.toFilingProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingProfileViews.toFilingProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
