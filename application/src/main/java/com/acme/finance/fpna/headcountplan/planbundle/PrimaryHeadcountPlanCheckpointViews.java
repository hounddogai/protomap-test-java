package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryHeadcountPlanCheckpointViews {
    private PrimaryHeadcountPlanCheckpointViews() {}

    public static PrimaryHeadcountPlanCheckpointView toPrimaryHeadcountPlanCheckpointView(PrimaryHeadcountPlanCheckpoint item) {
        return new PrimaryHeadcountPlanCheckpointView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getDescription(), 80),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getLedgerCode(), 64),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isVisible()),
                item.getChecksum(),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryHeadcountPlanCheckpointView> toPrimaryHeadcountPlanCheckpointViews(List<PrimaryHeadcountPlanCheckpoint> items) {
        List<PrimaryHeadcountPlanCheckpointView> views = new ArrayList<>();
        for (PrimaryHeadcountPlanCheckpoint item : items) {
            views.add(toPrimaryHeadcountPlanCheckpointView(item));
        }
        return views;
    }

    public static double sumPrimaryHeadcountPlanCheckpointView(PrimaryHeadcountPlanCheckpointView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedScore = Double.parseDouble(view.score());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedBudget + parsedScore + (double) parsedSequence;
    }
}
