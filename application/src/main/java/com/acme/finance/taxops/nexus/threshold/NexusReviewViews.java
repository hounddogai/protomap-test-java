package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusReviewViews {
    private NexusReviewViews() {}

    public static NexusReviewView toNexusReviewView(NexusReview item) {
        return new NexusReviewView(
                item.getCode(),
                item.getName(),
                item.getSegment(),
                Text.truncate(item.getDescription(), 120),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusReviewView> toNexusReviewViews(List<NexusReview> items) {
        List<NexusReviewView> views = new ArrayList<>();
        for (NexusReview item : items) {
            views.add(toNexusReviewView(item));
        }
        return views;
    }

    public static double sumNexusReviewView(NexusReviewView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedBookingDate + parsedCeiling;
    }
}
