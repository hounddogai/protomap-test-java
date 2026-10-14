package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.text.Text;

/** A right of use plan. Its code is unique within a tenant. */
public final class RightOfUsePlan {
    private final String code;
    private final String label;
    private int version;
    private final double ratio;
    private final int tenorDays;
    private final String fiscalPeriod;
    private final double amount;
    private final boolean active;
    private final String name;
    private final String entityCode;
    private RightOfUsePlanStatus status;

    public RightOfUsePlan(
            String code,
            String label,
            int version,
            double ratio,
            int tenorDays,
            String fiscalPeriod,
            double amount,
            boolean active,
            String name,
            String entityCode,
            RightOfUsePlanStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.ratio = ratio;
        this.tenorDays = tenorDays;
        this.fiscalPeriod = fiscalPeriod;
        this.amount = amount;
        this.active = active;
        this.name = name;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRatio() {
        return ratio;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isActive() {
        return active;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public RightOfUsePlanStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUsePlanStatus status) {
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

    public boolean canMoveTo(RightOfUsePlanStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RightOfUsePlanStatus.CLOSED;
            }
            case PENDING -> {
                return next == RightOfUsePlanStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == RightOfUsePlanStatus.SUSPENDED || next == RightOfUsePlanStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RightOfUsePlanStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUsePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netExposure() {
        return Math.round((ratio + amount) * 100.0) / 100.0;
    }

    public RightOfUsePlan copy() {
        return new RightOfUsePlan(
                code,
                label,
                version,
                ratio,
                tenorDays,
                fiscalPeriod,
                amount,
                active,
                name,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
