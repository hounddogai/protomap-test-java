package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.text.Text;

/** One deferral metric, with what the planners need to act on it. */
public final class DeferralMetric {
    private String code;
    private String title;
    private double amount;
    private double ceiling;
    private final String counterparty;
    private final int batchSize;
    private final int limit;
    private int version;
    private int endsAt;
    private final double exposure;
    private DeferralMetricStatus status;

    public DeferralMetric(
            String code,
            String title,
            double amount,
            double ceiling,
            String counterparty,
            int batchSize,
            int limit,
            int version,
            int endsAt,
            double exposure,
            DeferralMetricStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.ceiling = ceiling;
        this.counterparty = counterparty;
        this.batchSize = batchSize;
        this.limit = limit;
        this.version = version;
        this.endsAt = endsAt;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getLimit() {
        return limit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getExposure() {
        return exposure;
    }

    public DeferralMetricStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralMetricStatus status) {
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

    public boolean canMoveTo(DeferralMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == DeferralMetricStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == DeferralMetricStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DeferralMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedExposure() {
        return Math.round((double) limit * ceiling * 100.0) / 100.0;
    }

    public DeferralMetric copy() {
        return new DeferralMetric(
                code,
                title,
                amount,
                ceiling,
                counterparty,
                batchSize,
                limit,
                version,
                endsAt,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
