package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("code-617", "title-15");
        PrimaryRightOfUseManifestView view = PrimaryRightOfUseManifestViews.toPrimaryRightOfUseManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryRightOfUseManifestViews.toPrimaryRightOfUseManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
