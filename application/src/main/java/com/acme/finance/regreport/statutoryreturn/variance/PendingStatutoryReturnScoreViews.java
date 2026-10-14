package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingStatutoryReturnScoreViews {
    private PendingStatutoryReturnScoreViews() {}

    public static PendingStatutoryReturnScoreView toPendingStatutoryReturnScoreView(PendingStatutoryReturnScore item) {
        return new PendingStatutoryReturnScoreView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getLabel(),
                Text.truncate(item.getEntityCode(), 80),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingStatutoryReturnScoreView> toPendingStatutoryReturnScoreViews(List<PendingStatutoryReturnScore> items) {
        List<PendingStatutoryReturnScoreView> views = new ArrayList<>();
        for (PendingStatutoryReturnScore item : items) {
            views.add(toPendingStatutoryReturnScoreView(item));
        }
        return views;
    }

    public static double sumPendingStatutoryReturnScoreView(PendingStatutoryReturnScoreView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedEndsAt + parsedApprovalLimit + (double) parsedQuantity;
    }
}
