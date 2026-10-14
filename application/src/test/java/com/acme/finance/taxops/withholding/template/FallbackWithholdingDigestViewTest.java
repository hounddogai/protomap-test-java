package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackWithholdingDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackWithholdingDigest item = FallbackWithholdingDigests.newFallbackWithholdingDigest("code-207", "name-812");
        FallbackWithholdingDigestView view = FallbackWithholdingDigestViews.toFallbackWithholdingDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackWithholdingDigestViews.toFallbackWithholdingDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
