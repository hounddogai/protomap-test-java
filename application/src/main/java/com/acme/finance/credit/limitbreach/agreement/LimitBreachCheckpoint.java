package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.text.Text;

/** One limit breach checkpoint, with what the planners need to act on it. */
public final class LimitBreachCheckpoint {
    private final String code;
    private final String title;
    private final int limit;
    private final String unit;
    private int batchSize;
    private final boolean archived;
    private final double taxRate;
    private final String country;
    private final String fiscalPeriod;
    private double weight;
    private LimitBreachCheckpointStatus status;

    public LimitBreachCheckpoint(
            String code,
            String title,
            int limit,
            String unit,
            int batchSize,
            boolean archived,
            double taxRate,
            String country,
            String fiscalPeriod,
            double weight,
            LimitBreachCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.unit = unit;
        this.batchSize = batchSize;
        this.archived = archived;
        this.taxRate = taxRate;
        this.country = country;
        this.fiscalPeriod = fiscalPeriod;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public String getUnit() {
        return unit;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCountry() {
        return country;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public LimitBreachCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "limit breach checkpoint", code);
    }

    public double adjustedValue() {
        return Math.round(taxRate * weight * 100.0) / 100.0;
    }

    public LimitBreachCheckpoint copy() {
        return new LimitBreachCheckpoint(
                code,
                title,
                limit,
                unit,
                batchSize,
                archived,
                taxRate,
                country,
                fiscalPeriod,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
