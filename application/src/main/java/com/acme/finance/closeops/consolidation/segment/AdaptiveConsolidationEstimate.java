package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;

/** A adaptive consolidation estimate as the consolidation team keeps it. */
public final class AdaptiveConsolidationEstimate {
    private final String code;
    private final String title;
    private final String currency;
    private final double exposure;
    private final String channel;
    private final int batchSize;
    private final String name;
    private AdaptiveConsolidationEstimateStatus status;

    public AdaptiveConsolidationEstimate(
            String code,
            String title,
            String currency,
            double exposure,
            String channel,
            int batchSize,
            String name,
            AdaptiveConsolidationEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.exposure = exposure;
        this.channel = channel;
        this.batchSize = batchSize;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public double getExposure() {
        return exposure;
    }

    public String getChannel() {
        return channel;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getName() {
        return name;
    }

    public AdaptiveConsolidationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveConsolidationEstimateStatus status) {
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

    public boolean canMoveTo(AdaptiveConsolidationEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AdaptiveConsolidationEstimateStatus.SUSPENDED || next == AdaptiveConsolidationEstimateStatus.CLOSED;
            }
            case PENDING -> {
                return next == AdaptiveConsolidationEstimateStatus.ACTIVE || next == AdaptiveConsolidationEstimateStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == AdaptiveConsolidationEstimateStatus.SUSPENDED || next == AdaptiveConsolidationEstimateStatus.CLOSED;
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

    public void moveTo(AdaptiveConsolidationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive consolidation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) batchSize + exposure) * 100.0) / 100.0;
    }

    public AdaptiveConsolidationEstimate copy() {
        return new AdaptiveConsolidationEstimate(code, title, currency, exposure, channel, batchSize, name, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
