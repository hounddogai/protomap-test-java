package com.acme.finance.cashmgmt.forecast.threshold;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a forecast threshold and its current status. */
public final class ForecastThreshold {
    private String code;
    private final String label;
    private int createdAt;
    private final String entityCode;
    private final boolean archived;
    private final int batchSize;
    private final double margin;
    private final Map<String, String> attributes;
    private int version;
    private String ledgerCode;
    private ForecastThresholdStatus status;

    public ForecastThreshold(
            String code,
            String label,
            int createdAt,
            String entityCode,
            boolean archived,
            int batchSize,
            double margin,
            Map<String, String> attributes,
            int version,
            String ledgerCode,
            ForecastThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.entityCode = entityCode;
        this.archived = archived;
        this.batchSize = batchSize;
        this.margin = margin;
        this.attributes = attributes;
        this.version = version;
        this.ledgerCode = ledgerCode;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getMargin() {
        return margin;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public ForecastThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ForecastThresholdStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ForecastThresholdStatus.PUBLISHED || next == ForecastThresholdStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveTotal() {
        return Math.round(margin * (double) createdAt * 100.0) / 100.0;
    }

    public ForecastThreshold copy() {
        return new ForecastThreshold(
                code,
                label,
                createdAt,
                entityCode,
                archived,
                batchSize,
                margin,
                attributes,
                version,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
