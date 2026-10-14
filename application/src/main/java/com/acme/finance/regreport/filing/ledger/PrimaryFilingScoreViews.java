package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryFilingScoreViews {
    private PrimaryFilingScoreViews() {}

    public static PrimaryFilingScoreView toPrimaryFilingScoreView(PrimaryFilingScore item) {
        return new PrimaryFilingScoreView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getReviewer(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryFilingScoreView> toPrimaryFilingScoreViews(List<PrimaryFilingScore> items) {
        List<PrimaryFilingScoreView> views = new ArrayList<>();
        for (PrimaryFilingScore item : items) {
            views.add(toPrimaryFilingScoreView(item));
        }
        return views;
    }

    public static double sumPrimaryFilingScoreView(PrimaryFilingScoreView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedCapacity;
    }
}
