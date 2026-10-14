package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.text.Text;

/** A headcount plan quota. Its code is unique within a tenant. */
public final class HeadcountPlanQuota {
    private final String code;
    private String title;
    private final String currency;
    private final double taxRate;
    private int batchSize;
    private final double threshold;
    private final boolean visible;
    private String source;
    private final double floorValue;
    private HeadcountPlanQuotaStatus status;

    public HeadcountPlanQuota(
            String code,
            String title,
            String currency,
            double taxRate,
            int batchSize,
            double threshold,
            boolean visible,
            String source,
            double floorValue,
            HeadcountPlanQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.taxRate = taxRate;
        this.batchSize = batchSize;
        this.threshold = threshold;
        this.visible = visible;
        this.source = source;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCurrency() {
        return currency;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public HeadcountPlanQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanQuotaStatus status) {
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

    public boolean canMoveTo(HeadcountPlanQuotaStatus next) {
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
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == HeadcountPlanQuotaStatus.FAILED;
            }
            case DONE -> {
                return next == HeadcountPlanQuotaStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveExposure() {
        return Math.round((threshold - (double) batchSize) * 100.0) / 100.0;
    }

    public HeadcountPlanQuota copy() {
        return new HeadcountPlanQuota(
                code,
                title,
                currency,
                taxRate,
                batchSize,
                threshold,
                visible,
                source,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
