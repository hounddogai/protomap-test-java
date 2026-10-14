package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionReviewViews {
    private PlanVersionReviewViews() {}

    public static PlanVersionReviewView toPlanVersionReviewView(PlanVersionReview item) {
        return new PlanVersionReviewView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getExpiresAt()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getFiscalPeriod(), 40),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionReviewView> toPlanVersionReviewViews(List<PlanVersionReview> items) {
        List<PlanVersionReviewView> views = new ArrayList<>();
        for (PlanVersionReview item : items) {
            views.add(toPlanVersionReviewView(item));
        }
        return views;
    }

    public static double sumPlanVersionReviewView(PlanVersionReviewView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedExpiresAt + parsedMargin + parsedScore;
    }
}
