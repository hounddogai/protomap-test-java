package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement mapping and its current status. */
public final class RemeasurementMapping {
    private final String code;
    private final String title;
    private final int limit;
    private final String counterparty;
    private int valueDate;
    private String label;
    private int version;
    private final double fxRate;
    private final double principal;
    private RemeasurementMappingStatus status;

    public RemeasurementMapping(
            String code,
            String title,
            int limit,
            String counterparty,
            int valueDate,
            String label,
            int version,
            double fxRate,
            double principal,
            RemeasurementMappingStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.counterparty = counterparty;
        this.valueDate = valueDate;
        this.label = label;
        this.version = version;
        this.fxRate = fxRate;
        this.principal = principal;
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

    public String getCounterparty() {
        return counterparty;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getPrincipal() {
        return principal;
    }

    public RemeasurementMappingStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementMappingStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == RemeasurementMappingStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == RemeasurementMappingStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) version - (double) valueDate) * 100.0) / 100.0;
    }

    public RemeasurementMapping copy() {
        return new RemeasurementMapping(
                code,
                title,
                limit,
                counterparty,
                valueDate,
                label,
                version,
                fxRate,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
