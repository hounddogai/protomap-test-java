package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.text.Text;

/** The record of a default tax return request and its current status. */
public final class DefaultTaxReturnRequest {
    private String code;
    private String label;
    private int durationMinutes;
    private final String unit;
    private final int attempts;
    private final double maximum;
    private String locale;
    private final double approvalLimit;
    private final double ceiling;
    private DefaultTaxReturnRequestStatus status;

    public DefaultTaxReturnRequest(
            String code,
            String label,
            int durationMinutes,
            String unit,
            int attempts,
            double maximum,
            String locale,
            double approvalLimit,
            double ceiling,
            DefaultTaxReturnRequestStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.unit = unit;
        this.attempts = attempts;
        this.maximum = maximum;
        this.locale = locale;
        this.approvalLimit = approvalLimit;
        this.ceiling = ceiling;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getUnit() {
        return unit;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getCeiling() {
        return ceiling;
    }

    public DefaultTaxReturnRequestStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTaxReturnRequestStatus status) {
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

    public boolean canMoveTo(DefaultTaxReturnRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DefaultTaxReturnRequestStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DefaultTaxReturnRequestStatus.COMPLETED;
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

    public void moveTo(DefaultTaxReturnRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default tax return request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round(((double) attempts - approvalLimit) * 100.0) / 100.0;
    }

    public DefaultTaxReturnRequest copy() {
        return new DefaultTaxReturnRequest(
                code,
                label,
                durationMinutes,
                unit,
                attempts,
                maximum,
                locale,
                approvalLimit,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
