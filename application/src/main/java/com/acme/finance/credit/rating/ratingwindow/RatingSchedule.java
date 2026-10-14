package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.text.Text;

/** The record of a rating schedule and its current status. */
public final class RatingSchedule {
    private final String code;
    private final String label;
    private int version;
    private final String description;
    private final int graceDays;
    private final String category;
    private final int revision;
    private final double amount;
    private RatingScheduleStatus status;

    public RatingSchedule(
            String code,
            String label,
            int version,
            String description,
            int graceDays,
            String category,
            int revision,
            double amount,
            RatingScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.description = description;
        this.graceDays = graceDays;
        this.category = category;
        this.revision = revision;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCategory() {
        return category;
    }

    public int getRevision() {
        return revision;
    }

    public double getAmount() {
        return amount;
    }

    public RatingScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(RatingScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingScheduleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedLoad() {
        return Math.round(((double) version + amount) * 100.0) / 100.0;
    }

    public RatingSchedule copy() {
        return new RatingSchedule(code, label, version, description, graceDays, category, revision, amount, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
