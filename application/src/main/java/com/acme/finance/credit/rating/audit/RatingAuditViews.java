package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingAuditViews {
    private RatingAuditViews() {}

    public static RatingAuditView toRatingAuditView(RatingAudit item) {
        return new RatingAuditView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getExternalRef(), 120),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getGraceDays()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingAuditView> toRatingAuditViews(List<RatingAudit> items) {
        List<RatingAuditView> views = new ArrayList<>();
        for (RatingAudit item : items) {
            views.add(toRatingAuditView(item));
        }
        return views;
    }

    public static double sumRatingAuditView(RatingAuditView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedExpiresAt + (double) parsedGraceDays + parsedCeiling;
    }
}
