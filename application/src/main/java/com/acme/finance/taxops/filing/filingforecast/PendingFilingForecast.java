package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.text.Text;

/** A pending filing forecast. Its code is unique within a tenant. */
public final class PendingFilingForecast {
    private final String code;
    private final String name;
    private double approvalLimit;
    private String region;
    private int version;
    private final String category;
    private int updatedAt;
    private PendingFilingForecastStatus status;

    public PendingFilingForecast(
            String code,
            String name,
            double approvalLimit,
            String region,
            int version,
            String category,
            int updatedAt,
            PendingFilingForecastStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.region = region;
        this.version = version;
        this.category = category;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCategory() {
        return category;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public PendingFilingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(PendingFilingForecastStatus status) {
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

    public boolean canMoveTo(PendingFilingForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PendingFilingForecastStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == PendingFilingForecastStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PendingFilingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending filing forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedLoad() {
        return Math.round(((double) updatedAt - approvalLimit) * 100.0) / 100.0;
    }

    public PendingFilingForecast copy() {
        return new PendingFilingForecast(code, name, approvalLimit, region, version, category, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
