package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.text.Text;

/** A manual period close claim as the period close team keeps it. */
public final class ManualPeriodCloseClaim {
    private String code;
    private final String label;
    private double ceiling;
    private int windowDays;
    private String entityCode;
    private final int limit;
    private String costCenter;
    private final int durationMinutes;
    private final String unit;
    private final double amount;
    private int version;
    private ManualPeriodCloseClaimStatus status;

    public ManualPeriodCloseClaim(
            String code,
            String label,
            double ceiling,
            int windowDays,
            String entityCode,
            int limit,
            String costCenter,
            int durationMinutes,
            String unit,
            double amount,
            int version,
            ManualPeriodCloseClaimStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.windowDays = windowDays;
        this.entityCode = entityCode;
        this.limit = limit;
        this.costCenter = costCenter;
        this.durationMinutes = durationMinutes;
        this.unit = unit;
        this.amount = amount;
        this.version = version;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getLimit() {
        return limit;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getUnit() {
        return unit;
    }

    public double getAmount() {
        return amount;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public ManualPeriodCloseClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPeriodCloseClaimStatus status) {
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

    public boolean canMoveTo(ManualPeriodCloseClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ManualPeriodCloseClaimStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ManualPeriodCloseClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual period close claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedVolume() {
        return Math.round(ceiling * amount * 100.0) / 100.0;
    }

    public ManualPeriodCloseClaim copy() {
        return new ManualPeriodCloseClaim(
                code,
                label,
                ceiling,
                windowDays,
                entityCode,
                limit,
                costCenter,
                durationMinutes,
                unit,
                amount,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
