package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;

/** A credit line variance. Its code is unique within a tenant. */
public final class CreditLineVariance {
    private String code;
    private String name;
    private final String entityCode;
    private String unit;
    private int graceDays;
    private int tenorDays;
    private final double interestRate;
    private CreditLineVarianceStatus status;

    public CreditLineVariance(
            String code,
            String name,
            String entityCode,
            String unit,
            int graceDays,
            int tenorDays,
            double interestRate,
            CreditLineVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.unit = unit;
        this.graceDays = graceDays;
        this.tenorDays = tenorDays;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public CreditLineVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineVarianceStatus status) {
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

    public boolean canMoveTo(CreditLineVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == CreditLineVarianceStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == CreditLineVarianceStatus.COMPLETED;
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

    public void moveTo(CreditLineVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round((double) tenorDays * interestRate * 100.0) / 100.0;
    }

    public CreditLineVariance copy() {
        return new CreditLineVariance(code, name, entityCode, unit, graceDays, tenorDays, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
