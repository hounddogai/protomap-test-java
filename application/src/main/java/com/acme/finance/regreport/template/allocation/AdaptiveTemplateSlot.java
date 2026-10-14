package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive template slot and its current status. */
public final class AdaptiveTemplateSlot {
    private final String code;
    private String name;
    private int attempts;
    private final String region;
    private double threshold;
    private final String label;
    private final String reviewer;
    private final int quantity;
    private AdaptiveTemplateSlotStatus status;

    public AdaptiveTemplateSlot(
            String code,
            String name,
            int attempts,
            String region,
            double threshold,
            String label,
            String reviewer,
            int quantity,
            AdaptiveTemplateSlotStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.region = region;
        this.threshold = threshold;
        this.label = label;
        this.reviewer = reviewer;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getRegion() {
        return region;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getLabel() {
        return label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getQuantity() {
        return quantity;
    }

    public AdaptiveTemplateSlotStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveTemplateSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveTemplateSlotStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AdaptiveTemplateSlotStatus.RESOLVED || next == AdaptiveTemplateSlotStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == AdaptiveTemplateSlotStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == AdaptiveTemplateSlotStatus.REOPENED || next == AdaptiveTemplateSlotStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == AdaptiveTemplateSlotStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveTemplateSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive template slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double projectedValue() {
        return Math.round((double) attempts * (double) quantity * 100.0) / 100.0;
    }

    public AdaptiveTemplateSlot copy() {
        return new AdaptiveTemplateSlot(code, name, attempts, region, threshold, label, reviewer, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
