package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.text.Text;

/** A batched reconciliation forecast as the reconciliation team keeps it. */
public final class BatchedReconciliationForecast {
    private final String code;
    private final String label;
    private final String notes;
    private final String title;
    private final double cost;
    private final int durationMinutes;
    private final String unit;
    private int updatedAt;
    private final int graceDays;
    private final int startsAt;
    private BatchedReconciliationForecastStatus status;

    public BatchedReconciliationForecast(
            String code,
            String label,
            String notes,
            String title,
            double cost,
            int durationMinutes,
            String unit,
            int updatedAt,
            int graceDays,
            int startsAt,
            BatchedReconciliationForecastStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.title = title;
        this.cost = cost;
        this.durationMinutes = durationMinutes;
        this.unit = unit;
        this.updatedAt = updatedAt;
        this.graceDays = graceDays;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getNotes() {
        return notes;
    }

    public String getTitle() {
        return title;
    }

    public double getCost() {
        return cost;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getUnit() {
        return unit;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public BatchedReconciliationForecastStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedReconciliationForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedReconciliationForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BatchedReconciliationForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedReconciliationForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched reconciliation forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "batched reconciliation forecast", code);
    }

    public double netExposure() {
        return Math.round((double) updatedAt * (double) durationMinutes * 100.0) / 100.0;
    }

    public BatchedReconciliationForecast copy() {
        return new BatchedReconciliationForecast(
                code,
                label,
                notes,
                title,
                cost,
                durationMinutes,
                unit,
                updatedAt,
                graceDays,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
