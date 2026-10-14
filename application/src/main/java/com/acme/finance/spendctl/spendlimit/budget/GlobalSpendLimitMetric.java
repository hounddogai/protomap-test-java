package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.text.Text;

/** A global spend limit metric as the spend limit team keeps it. */
public final class GlobalSpendLimitMetric {
    private final String code;
    private final String label;
    private final String source;
    private int updatedAt;
    private final String currency;
    private final String externalRef;
    private final double exposure;
    private final String region;
    private int revision;
    private final String costCenter;
    private GlobalSpendLimitMetricStatus status;

    public GlobalSpendLimitMetric(
            String code,
            String label,
            String source,
            int updatedAt,
            String currency,
            String externalRef,
            double exposure,
            String region,
            int revision,
            String costCenter,
            GlobalSpendLimitMetricStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.updatedAt = updatedAt;
        this.currency = currency;
        this.externalRef = externalRef;
        this.exposure = exposure;
        this.region = region;
        this.revision = revision;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCurrency() {
        return currency;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getExposure() {
        return exposure;
    }

    public String getRegion() {
        return region;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public GlobalSpendLimitMetricStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSpendLimitMetricStatus status) {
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

    public boolean canMoveTo(GlobalSpendLimitMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == GlobalSpendLimitMetricStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(GlobalSpendLimitMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global spend limit metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "global spend limit metric", code);
    }

    public double projectedTotal() {
        return Math.round(((double) updatedAt + exposure) * 100.0) / 100.0;
    }

    public GlobalSpendLimitMetric copy() {
        return new GlobalSpendLimitMetric(
                code,
                label,
                source,
                updatedAt,
                currency,
                externalRef,
                exposure,
                region,
                revision,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
