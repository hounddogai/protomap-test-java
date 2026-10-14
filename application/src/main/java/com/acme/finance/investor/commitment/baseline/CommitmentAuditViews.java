package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentAuditViews {
    private CommitmentAuditViews() {}

    public static CommitmentAuditView toCommitmentAuditView(CommitmentAudit item) {
        return new CommitmentAuditView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Text.truncate(item.getUnit(), 120),
                Text.truncate(item.getExternalRef(), 40),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getNotes(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentAuditView> toCommitmentAuditViews(List<CommitmentAudit> items) {
        List<CommitmentAuditView> views = new ArrayList<>();
        for (CommitmentAudit item : items) {
            views.add(toCommitmentAuditView(item));
        }
        return views;
    }

    public static double sumCommitmentAuditView(CommitmentAuditView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedDurationMinutes + parsedMaximum + parsedRate;
    }
}
