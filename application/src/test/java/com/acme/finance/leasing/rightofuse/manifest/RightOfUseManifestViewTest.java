package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUseManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUseManifest item = RightOfUseManifests.newRightOfUseManifest("code-361", "title-510");
        RightOfUseManifestView view = RightOfUseManifestViews.toRightOfUseManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUseManifestViews.toRightOfUseManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
