package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.text.Text;

/** A pool estimate. Its code is unique within a tenant. */
public final class PoolEstimate {
    private String code;
    private final String label;
    private final String notes;
    private int durationMinutes;
    private final double amount;
    private double margin;
    private int tenorDays;
    private String counterparty;
    private final String costCenter;
    private PoolEstimateStatus status;

    public PoolEstimate(
            String code,
            String label,
            String notes,
            int durationMinutes,
            double amount,
            double margin,
            int tenorDays,
            String counterparty,
            String costCenter,
            PoolEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.durationMinutes = durationMinutes;
        this.amount = amount;
        this.margin = margin;
        this.tenorDays = tenorDays;
        this.counterparty = counterparty;
        this.costCenter = costCenter;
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

    public String getNotes() {
        return notes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getAmount() {
        return amount;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public PoolEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(PoolEstimateStatus status) {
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

    public boolean canMoveTo(PoolEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PoolEstimateStatus.IN_PROGRESS || next == PoolEstimateStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == PoolEstimateStatus.CANCELLED;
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

    public void moveTo(PoolEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedTotal() {
        return Math.round((margin - amount) * 100.0) / 100.0;
    }

    public PoolEstimate copy() {
        return new PoolEstimate(
                code,
                label,
                notes,
                durationMinutes,
                amount,
                margin,
                tenorDays,
                counterparty,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
