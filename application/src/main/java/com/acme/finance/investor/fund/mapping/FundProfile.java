package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.text.Text;

/** A fund profile. Its code is unique within a tenant. */
public final class FundProfile {
    private final String code;
    private final String name;
    private final int priority;
    private final String entityCode;
    private final double ceiling;
    private final int durationMinutes;
    private FundProfileStatus status;

    public FundProfile(
            String code,
            String name,
            int priority,
            String entityCode,
            double ceiling,
            int durationMinutes,
            FundProfileStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.entityCode = entityCode;
        this.ceiling = ceiling;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public FundProfileStatus getStatus() {
        return status;
    }

    public void setStatus(FundProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundProfileStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FundProfileStatus.PUBLISHED || next == FundProfileStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == FundProfileStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(FundProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fund profile", code);
    }

    public double projectedExposure() {
        return Math.round((ceiling + (double) durationMinutes) * 100.0) / 100.0;
    }

    public FundProfile copy() {
        return new FundProfile(code, name, priority, entityCode, ceiling, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
