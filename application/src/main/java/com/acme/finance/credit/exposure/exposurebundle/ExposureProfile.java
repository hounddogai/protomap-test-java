package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.text.Text;

/** A exposure profile. Its code is unique within a tenant. */
public final class ExposureProfile {
    private final String code;
    private final String name;
    private double fxRate;
    private double cost;
    private final String description;
    private int expiresAt;
    private final String category;
    private final double minimum;
    private final String counterparty;
    private ExposureProfileStatus status;

    public ExposureProfile(
            String code,
            String name,
            double fxRate,
            double cost,
            String description,
            int expiresAt,
            String category,
            double minimum,
            String counterparty,
            ExposureProfileStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.cost = cost;
        this.description = description;
        this.expiresAt = expiresAt;
        this.category = category;
        this.minimum = minimum;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getDescription() {
        return description;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCategory() {
        return category;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public ExposureProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureProfileStatus status) {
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

    public boolean canMoveTo(ExposureProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ExposureProfileStatus.COMPLETED || next == ExposureProfileStatus.CANCELLED;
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

    public void moveTo(ExposureProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "exposure profile", code);
    }

    public double projectedLoad() {
        return Math.round((minimum - cost) * 100.0) / 100.0;
    }

    public ExposureProfile copy() {
        return new ExposureProfile(
                code,
                name,
                fxRate,
                cost,
                description,
                expiresAt,
                category,
                minimum,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
