package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.text.Text;

/** A collateral metric. Its code is unique within a tenant. */
public final class CollateralMetric {
    private final String code;
    private final String label;
    private final boolean pinned;
    private final String source;
    private final String region;
    private int version;
    private final String summary;
    private final String counterparty;
    private int expiresAt;
    private final String entityCode;
    private CollateralMetricStatus status;

    public CollateralMetric(
            String code,
            String label,
            boolean pinned,
            String source,
            String region,
            int version,
            String summary,
            String counterparty,
            int expiresAt,
            String entityCode,
            CollateralMetricStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.source = source;
        this.region = region;
        this.version = version;
        this.summary = summary;
        this.counterparty = counterparty;
        this.expiresAt = expiresAt;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSource() {
        return source;
    }

    public String getRegion() {
        return region;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSummary() {
        return summary;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public CollateralMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralMetricStatus status) {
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

    public boolean canMoveTo(CollateralMetricStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CollateralMetricStatus.REOPENED || next == CollateralMetricStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CollateralMetricStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CollateralMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) version + (double) expiresAt) * 100.0) / 100.0;
    }

    public CollateralMetric copy() {
        return new CollateralMetric(
                code,
                label,
                pinned,
                source,
                region,
                version,
                summary,
                counterparty,
                expiresAt,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
