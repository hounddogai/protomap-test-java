package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.text.Text;

/** A filing override as the filing team keeps it. */
public final class FilingOverride {
    private final String code;
    private final String name;
    private final double exposure;
    private final int durationMinutes;
    private final double approvalLimit;
    private final int valueDate;
    private FilingOverrideStatus status;

    public FilingOverride(
            String code,
            String name,
            double exposure,
            int durationMinutes,
            double approvalLimit,
            int valueDate,
            FilingOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.durationMinutes = durationMinutes;
        this.approvalLimit = approvalLimit;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getExposure() {
        return exposure;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public FilingOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(FilingOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FilingOverrideStatus.GRANTED || next == FilingOverrideStatus.REVOKED;
            }
            case GRANTED -> {
                return next == FilingOverrideStatus.REVOKED || next == FilingOverrideStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == FilingOverrideStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FilingOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round(((double) durationMinutes - approvalLimit) * 100.0) / 100.0;
    }

    public FilingOverride copy() {
        return new FilingOverride(code, name, exposure, durationMinutes, approvalLimit, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
