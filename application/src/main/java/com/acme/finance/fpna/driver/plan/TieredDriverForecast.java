package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.text.Text;

/** The record of a tiered driver forecast and its current status. */
public final class TieredDriverForecast {
    private String code;
    private String name;
    private double cost;
    private final String checksum;
    private final double fxRate;
    private String summary;
    private TieredDriverForecastStatus status;

    public TieredDriverForecast(
            String code,
            String name,
            double cost,
            String checksum,
            double fxRate,
            String summary,
            TieredDriverForecastStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.checksum = checksum;
        this.fxRate = fxRate;
        this.summary = summary;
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

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public TieredDriverForecastStatus getStatus() {
        return status;
    }

    public void setStatus(TieredDriverForecastStatus status) {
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

    public boolean canMoveTo(TieredDriverForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == TieredDriverForecastStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredDriverForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered driver forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveLoad() {
        return Math.round((cost - fxRate) * 100.0) / 100.0;
    }

    public TieredDriverForecast copy() {
        return new TieredDriverForecast(code, name, cost, checksum, fxRate, summary, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
