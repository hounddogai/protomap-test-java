package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.text.Text;

/** A validation baseline. Its code is unique within a tenant. */
public final class ValidationBaseline {
    private final String code;
    private final String label;
    private final String checksum;
    private final String timezone;
    private final double fxRate;
    private ValidationBaselineStatus status;

    public ValidationBaseline(
            String code,
            String label,
            String checksum,
            String timezone,
            double fxRate,
            ValidationBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.timezone = timezone;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getFxRate() {
        return fxRate;
    }

    public ValidationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationBaselineStatus status) {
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

    public boolean canMoveTo(ValidationBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ValidationBaselineStatus.ACTIVE || next == ValidationBaselineStatus.CLOSED;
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

    public void moveTo(ValidationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return fxRate;
    }

    public ValidationBaseline copy() {
        return new ValidationBaseline(code, label, checksum, timezone, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
