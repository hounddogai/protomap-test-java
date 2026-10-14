package com.acme.finance.investor.commitment.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CommitmentWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CommitmentWindow item = CommitmentWindows.newCommitmentWindow("code-587", "name-699");
        CommitmentWindowView view = CommitmentWindowViews.toCommitmentWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CommitmentWindowViews.toCommitmentWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
