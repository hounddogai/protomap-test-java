package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.text.Text;

/** The record of a period close variance and its current status. */
public final class PeriodCloseVariance {
    private final String code;
    private final String title;
    private String segment;
    private String description;
    private final boolean archived;
    private final String notes;
    private final int windowDays;
    private int capacity;
    private final double weight;
    private final int limit;
    private final String glAccount;
    private PeriodCloseVarianceStatus status;

    public PeriodCloseVariance(
            String code,
            String title,
            String segment,
            String description,
            boolean archived,
            String notes,
            int windowDays,
            int capacity,
            double weight,
            int limit,
            String glAccount,
            PeriodCloseVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.description = description;
        this.archived = archived;
        this.notes = notes;
        this.windowDays = windowDays;
        this.capacity = capacity;
        this.weight = weight;
        this.limit = limit;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getNotes() {
        return notes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getWeight() {
        return weight;
    }

    public int getLimit() {
        return limit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public PeriodCloseVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PeriodCloseVarianceStatus.COMPLETED || next == PeriodCloseVarianceStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == PeriodCloseVarianceStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round(((double) capacity + weight) * 100.0) / 100.0;
    }

    public PeriodCloseVariance copy() {
        return new PeriodCloseVariance(
                code,
                title,
                segment,
                description,
                archived,
                notes,
                windowDays,
                capacity,
                weight,
                limit,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
