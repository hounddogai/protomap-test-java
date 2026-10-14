package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.text.Text;

/** One rolling validation segment, with what the planners need to act on it. */
public final class RollingValidationSegment {
    private final String code;
    private String label;
    private final int limit;
    private double maximum;
    private String ownerId;
    private RollingValidationSegmentStatus status;

    public RollingValidationSegment(
            String code,
            String label,
            int limit,
            double maximum,
            String ownerId,
            RollingValidationSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.maximum = maximum;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLimit() {
        return limit;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public RollingValidationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RollingValidationSegmentStatus status) {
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

    public boolean canMoveTo(RollingValidationSegmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingValidationSegmentStatus.PENDING || next == RollingValidationSegmentStatus.CLOSED;
            }
            case PENDING -> {
                return next == RollingValidationSegmentStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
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

    public void moveTo(RollingValidationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling validation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedVolume() {
        return Math.round(((double) limit - maximum) * 100.0) / 100.0;
    }

    public RollingValidationSegment copy() {
        return new RollingValidationSegment(code, label, limit, maximum, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
