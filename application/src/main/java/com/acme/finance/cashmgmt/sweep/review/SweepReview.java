package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.text.Text;

/** One sweep review, with what the planners need to act on it. */
public final class SweepReview {
    private String code;
    private String title;
    private final String source;
    private final boolean active;
    private final boolean archived;
    private double floorValue;
    private SweepReviewStatus status;

    public SweepReview(
            String code,
            String title,
            String source,
            boolean active,
            boolean archived,
            double floorValue,
            SweepReviewStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.active = active;
        this.archived = archived;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSource() {
        return source;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public SweepReviewStatus getStatus() {
        return status;
    }

    public void setStatus(SweepReviewStatus status) {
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

    public boolean canMoveTo(SweepReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SweepReviewStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "sweep review", code);
    }

    public double measuredValue() {
        return floorValue;
    }

    public SweepReview copy() {
        return new SweepReview(code, title, source, active, archived, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
