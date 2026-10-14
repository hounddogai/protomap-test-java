package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;

/** A elimination record. Its code is unique within a tenant. */
public final class EliminationRecord {
    private String code;
    private String title;
    private final double floorValue;
    private double interestRate;
    private final int limit;
    private String unit;
    private EliminationRecordStatus status;

    public EliminationRecord(
            String code,
            String title,
            double floorValue,
            double interestRate,
            int limit,
            String unit,
            EliminationRecordStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.interestRate = interestRate;
        this.limit = limit;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getLimit() {
        return limit;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public EliminationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationRecordStatus status) {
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

    public boolean canMoveTo(EliminationRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == EliminationRecordStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(EliminationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedTotal() {
        return Math.round(floorValue * (double) limit * 100.0) / 100.0;
    }

    public EliminationRecord copy() {
        return new EliminationRecord(code, title, floorValue, interestRate, limit, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
