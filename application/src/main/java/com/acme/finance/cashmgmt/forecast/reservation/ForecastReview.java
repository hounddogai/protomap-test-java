package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.text.Text;

/** A forecast review. Its code is unique within a tenant. */
public final class ForecastReview {
    private final String code;
    private String label;
    private int createdAt;
    private final boolean visible;
    private String costCenter;
    private final int limit;
    private final String checksum;
    private final String glAccount;
    private final String ledgerCode;
    private ForecastReviewStatus status;

    public ForecastReview(
            String code,
            String label,
            int createdAt,
            boolean visible,
            String costCenter,
            int limit,
            String checksum,
            String glAccount,
            String ledgerCode,
            ForecastReviewStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.visible = visible;
        this.costCenter = costCenter;
        this.limit = limit;
        this.checksum = checksum;
        this.glAccount = glAccount;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getLimit() {
        return limit;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public ForecastReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ForecastReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "forecast review", code);
    }

    public double projectedVolume() {
        return Math.round(((double) createdAt + (double) limit) * 100.0) / 100.0;
    }

    public ForecastReview copy() {
        return new ForecastReview(
                code,
                label,
                createdAt,
                visible,
                costCenter,
                limit,
                checksum,
                glAccount,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
