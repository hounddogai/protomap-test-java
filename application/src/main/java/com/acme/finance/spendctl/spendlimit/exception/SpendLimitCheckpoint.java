package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.text.Text;

/** The record of a spend limit checkpoint and its current status. */
public final class SpendLimitCheckpoint {
    private final String code;
    private final String title;
    private final String entityCode;
    private final double fxRate;
    private final String fiscalPeriod;
    private SpendLimitCheckpointStatus status;

    public SpendLimitCheckpoint(
            String code,
            String title,
            String entityCode,
            double fxRate,
            String fiscalPeriod,
            SpendLimitCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.fxRate = fxRate;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public SpendLimitCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitCheckpointStatus status) {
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

    public boolean canMoveTo(SpendLimitCheckpointStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SpendLimitCheckpointStatus.REJECTED || next == SpendLimitCheckpointStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == SpendLimitCheckpointStatus.REJECTED || next == SpendLimitCheckpointStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == SpendLimitCheckpointStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return fxRate;
    }

    public SpendLimitCheckpoint copy() {
        return new SpendLimitCheckpoint(code, title, entityCode, fxRate, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
