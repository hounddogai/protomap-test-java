package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.text.Text;

/** One fallback cash position quota, with what the planners need to act on it. */
public final class FallbackCashPositionQuota {
    private String code;
    private final String label;
    private int updatedAt;
    private double margin;
    private final int graceDays;
    private final String counterparty;
    private int batchSize;
    private FallbackCashPositionQuotaStatus status;

    public FallbackCashPositionQuota(
            String code,
            String label,
            int updatedAt,
            double margin,
            int graceDays,
            String counterparty,
            int batchSize,
            FallbackCashPositionQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.margin = margin;
        this.graceDays = graceDays;
        this.counterparty = counterparty;
        this.batchSize = batchSize;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public FallbackCashPositionQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCashPositionQuotaStatus status) {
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

    public boolean canMoveTo(FallbackCashPositionQuotaStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FallbackCashPositionQuotaStatus.IN_REVIEW || next == FallbackCashPositionQuotaStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == FallbackCashPositionQuotaStatus.REOPENED;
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

    public void moveTo(FallbackCashPositionQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback cash position quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netTotal() {
        return Math.round(((double) batchSize + margin) * 100.0) / 100.0;
    }

    public FallbackCashPositionQuota copy() {
        return new FallbackCashPositionQuota(
                code,
                label,
                updatedAt,
                margin,
                graceDays,
                counterparty,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
