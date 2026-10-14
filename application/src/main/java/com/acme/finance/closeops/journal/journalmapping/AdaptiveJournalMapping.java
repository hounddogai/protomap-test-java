package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;

/** One adaptive journal mapping, with what the planners need to act on it. */
public final class AdaptiveJournalMapping {
    private final String code;
    private final String title;
    private final int valueDate;
    private final double taxRate;
    private final double cost;
    private final double maximum;
    private final boolean visible;
    private final String label;
    private final double rate;
    private final int priority;
    private final boolean active;
    private AdaptiveJournalMappingStatus status;

    public AdaptiveJournalMapping(
            String code,
            String title,
            int valueDate,
            double taxRate,
            double cost,
            double maximum,
            boolean visible,
            String label,
            double rate,
            int priority,
            boolean active,
            AdaptiveJournalMappingStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.taxRate = taxRate;
        this.cost = cost;
        this.maximum = maximum;
        this.visible = visible;
        this.label = label;
        this.rate = rate;
        this.priority = priority;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getCost() {
        return cost;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isActive() {
        return active;
    }

    public AdaptiveJournalMappingStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveJournalMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveJournalMappingStatus next) {
        switch (status) {
            case NEW -> {
                return next == AdaptiveJournalMappingStatus.DONE || next == AdaptiveJournalMappingStatus.FAILED;
            }
            case QUEUED -> {
                return next == AdaptiveJournalMappingStatus.DONE || next == AdaptiveJournalMappingStatus.FAILED;
            }
            case RUNNING -> {
                return next == AdaptiveJournalMappingStatus.FAILED;
            }
            case DONE -> {
                return next == AdaptiveJournalMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveJournalMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive journal mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedValue() {
        return Math.round((maximum + taxRate) * 100.0) / 100.0;
    }

    public AdaptiveJournalMapping copy() {
        return new AdaptiveJournalMapping(
                code,
                title,
                valueDate,
                taxRate,
                cost,
                maximum,
                visible,
                label,
                rate,
                priority,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
