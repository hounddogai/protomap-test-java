package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateReviewViews {
    private TemplateReviewViews() {}

    public static TemplateReviewView toTemplateReviewView(TemplateReview item) {
        return new TemplateReviewView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getFiscalPeriod(),
                Integer.toString(item.getExpiresAt()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateReviewView> toTemplateReviewViews(List<TemplateReview> items) {
        List<TemplateReviewView> views = new ArrayList<>();
        for (TemplateReview item : items) {
            views.add(toTemplateReviewView(item));
        }
        return views;
    }

    public static double sumTemplateReviewView(TemplateReviewView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedStartsAt + parsedCeiling + (double) parsedExpiresAt;
    }
}
