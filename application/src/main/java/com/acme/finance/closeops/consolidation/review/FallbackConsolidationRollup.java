package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.text.Text;

/** The record of a fallback consolidation rollup and its current status. */
public final class FallbackConsolidationRollup {
    private String code;
    private String title;
    private final String region;
    private final boolean approved;
    private final double principal;
    private final double maximum;
    private final String counterparty;
    private int priority;
    private final String source;
    private int updatedAt;
    private final String currency;
    private FallbackConsolidationRollupStatus status;

    public FallbackConsolidationRollup(
            String code,
            String title,
            String region,
            boolean approved,
            double principal,
            double maximum,
            String counterparty,
            int priority,
            String source,
            int updatedAt,
            String currency,
            FallbackConsolidationRollupStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.approved = approved;
        this.principal = principal;
        this.maximum = maximum;
        this.counterparty = counterparty;
        this.priority = priority;
        this.source = source;
        this.updatedAt = updatedAt;
        this.currency = currency;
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

    public String getRegion() {
        return region;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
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

    public FallbackConsolidationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackConsolidationRollupStatus status) {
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

    public boolean canMoveTo(FallbackConsolidationRollupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FallbackConsolidationRollupStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == FallbackConsolidationRollupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackConsolidationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback consolidation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedVolume() {
        return Math.round((double) updatedAt * (double) priority * 100.0) / 100.0;
    }

    public FallbackConsolidationRollup copy() {
        return new FallbackConsolidationRollup(
                code,
                title,
                region,
                approved,
                principal,
                maximum,
                counterparty,
                priority,
                source,
                updatedAt,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
