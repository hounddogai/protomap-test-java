package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.text.Text;

/** One deferral schedule, with what the planners need to act on it. */
public final class DeferralSchedule {
    private final String code;
    private final String name;
    private final String description;
    private final double interestRate;
    private final double exposure;
    private DeferralScheduleStatus status;

    public DeferralSchedule(
            String code,
            String name,
            String description,
            double interestRate,
            double exposure,
            DeferralScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.interestRate = interestRate;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getExposure() {
        return exposure;
    }

    public DeferralScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralScheduleStatus status) {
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

    public boolean canMoveTo(DeferralScheduleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DeferralScheduleStatus.REVOKED || next == DeferralScheduleStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == DeferralScheduleStatus.REVOKED || next == DeferralScheduleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == DeferralScheduleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DeferralScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netValue() {
        return Math.round(interestRate * exposure * 100.0) / 100.0;
    }

    public DeferralSchedule copy() {
        return new DeferralSchedule(code, name, description, interestRate, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
