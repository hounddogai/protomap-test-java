package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanCheckpointViews {
    private HeadcountPlanCheckpointViews() {}

    public static HeadcountPlanCheckpointView toHeadcountPlanCheckpointView(HeadcountPlanCheckpoint item) {
        return new HeadcountPlanCheckpointView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getAttempts()),
                item.getLocale(),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanCheckpointView> toHeadcountPlanCheckpointViews(List<HeadcountPlanCheckpoint> items) {
        List<HeadcountPlanCheckpointView> views = new ArrayList<>();
        for (HeadcountPlanCheckpoint item : items) {
            views.add(toHeadcountPlanCheckpointView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanCheckpointView(HeadcountPlanCheckpointView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedInterestRate + (double) parsedAttempts;
    }
}
