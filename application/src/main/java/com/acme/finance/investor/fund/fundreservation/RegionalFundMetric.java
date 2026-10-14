package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.text.Text;

/** One regional fund metric, with what the planners need to act on it. */
public final class RegionalFundMetric {
    private final String code;
    private final String name;
    private int version;
    private final int quantity;
    private final int revision;
    private final int batchSize;
    private final String fiscalPeriod;
    private RegionalFundMetricStatus status;

    public RegionalFundMetric(
            String code,
            String name,
            int version,
            int quantity,
            int revision,
            int batchSize,
            String fiscalPeriod,
            RegionalFundMetricStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.quantity = quantity;
        this.revision = revision;
        this.batchSize = batchSize;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getRevision() {
        return revision;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public RegionalFundMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalFundMetricStatus status) {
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

    public boolean canMoveTo(RegionalFundMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RegionalFundMetricStatus.IN_PROGRESS || next == RegionalFundMetricStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RegionalFundMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional fund metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round((double) quantity * (double) revision * 100.0) / 100.0;
    }

    public RegionalFundMetric copy() {
        return new RegionalFundMetric(code, name, version, quantity, revision, batchSize, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
