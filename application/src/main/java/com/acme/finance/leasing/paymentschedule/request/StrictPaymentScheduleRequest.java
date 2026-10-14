package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.text.Text;

/** A strict payment schedule request. Its code is unique within a tenant. */
public final class StrictPaymentScheduleRequest {
    private final String code;
    private final String label;
    private double exposure;
    private String timezone;
    private int attempts;
    private final double budget;
    private final boolean active;
    private final String costCenter;
    private final double principal;
    private int version;
    private StrictPaymentScheduleRequestStatus status;

    public StrictPaymentScheduleRequest(
            String code,
            String label,
            double exposure,
            String timezone,
            int attempts,
            double budget,
            boolean active,
            String costCenter,
            double principal,
            int version,
            StrictPaymentScheduleRequestStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.timezone = timezone;
        this.attempts = attempts;
        this.budget = budget;
        this.active = active;
        this.costCenter = costCenter;
        this.principal = principal;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isActive() {
        return active;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public StrictPaymentScheduleRequestStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPaymentScheduleRequestStatus status) {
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

    public boolean canMoveTo(StrictPaymentScheduleRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == StrictPaymentScheduleRequestStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == StrictPaymentScheduleRequestStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == StrictPaymentScheduleRequestStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == StrictPaymentScheduleRequestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StrictPaymentScheduleRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict payment schedule request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveLoad() {
        return Math.round((principal - budget) * 100.0) / 100.0;
    }

    public StrictPaymentScheduleRequest copy() {
        return new StrictPaymentScheduleRequest(
                code,
                label,
                exposure,
                timezone,
                attempts,
                budget,
                active,
                costCenter,
                principal,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
