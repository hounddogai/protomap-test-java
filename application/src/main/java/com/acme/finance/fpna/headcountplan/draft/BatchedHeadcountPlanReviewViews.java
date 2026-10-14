package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedHeadcountPlanReviewViews {
    private BatchedHeadcountPlanReviewViews() {}

    public static BatchedHeadcountPlanReviewView toBatchedHeadcountPlanReviewView(BatchedHeadcountPlanReview item) {
        return new BatchedHeadcountPlanReviewView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getCapacity()),
                item.getTimezone(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedHeadcountPlanReviewView> toBatchedHeadcountPlanReviewViews(List<BatchedHeadcountPlanReview> items) {
        List<BatchedHeadcountPlanReviewView> views = new ArrayList<>();
        for (BatchedHeadcountPlanReview item : items) {
            views.add(toBatchedHeadcountPlanReviewView(item));
        }
        return views;
    }

    public static double sumBatchedHeadcountPlanReviewView(BatchedHeadcountPlanReviewView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedFloorValue + (double) parsedCapacity + (double) parsedDurationMinutes;
    }
}
