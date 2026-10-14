package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a tiered exposure assignment and its current status. */
public final class TieredExposureAssignment {
    private final String code;
    private String title;
    private int startsAt;
    private double minimum;
    private final int endsAt;
    private final String segment;
    private String currency;
    private TieredExposureAssignmentStatus status;

    public TieredExposureAssignment(
            String code,
            String title,
            int startsAt,
            double minimum,
            int endsAt,
            String segment,
            String currency,
            TieredExposureAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.minimum = minimum;
        this.endsAt = endsAt;
        this.segment = segment;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public String getSegment() {
        return segment;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public TieredExposureAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(TieredExposureAssignmentStatus status) {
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

    public boolean canMoveTo(TieredExposureAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TieredExposureAssignmentStatus.CANCELLED;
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

    public void moveTo(TieredExposureAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered exposure assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) endsAt - minimum) * 100.0) / 100.0;
    }

    public TieredExposureAssignment copy() {
        return new TieredExposureAssignment(code, title, startsAt, minimum, endsAt, segment, currency, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
