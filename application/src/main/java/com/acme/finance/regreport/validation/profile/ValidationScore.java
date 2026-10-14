package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.text.Text;

/** One validation score, with what the planners need to act on it. */
public final class ValidationScore {
    private String code;
    private String label;
    private double threshold;
    private final boolean pinned;
    private double minimum;
    private final String timezone;
    private ValidationScoreStatus status;

    public ValidationScore(
            String code,
            String label,
            double threshold,
            boolean pinned,
            double minimum,
            String timezone,
            ValidationScoreStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.pinned = pinned;
        this.minimum = minimum;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getTimezone() {
        return timezone;
    }

    public ValidationScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationScoreStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationScoreStatus.REJECTED || next == ValidationScoreStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ValidationScoreStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ValidationScoreStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ValidationScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveTotal() {
        return Math.round((threshold + minimum) * 100.0) / 100.0;
    }

    public ValidationScore copy() {
        return new ValidationScore(code, label, threshold, pinned, minimum, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
