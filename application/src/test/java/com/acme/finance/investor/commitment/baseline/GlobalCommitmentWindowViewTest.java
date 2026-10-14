package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalCommitmentWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("code-726", "title-662");
        GlobalCommitmentWindowView view = GlobalCommitmentWindowViews.toGlobalCommitmentWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalCommitmentWindowViews.toGlobalCommitmentWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
