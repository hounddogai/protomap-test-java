package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FilingDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FilingDigest item = FilingDigests.newFilingDigest("code-172", "label-678");
        FilingDigestView view = FilingDigestViews.toFilingDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FilingDigestViews.toFilingDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
