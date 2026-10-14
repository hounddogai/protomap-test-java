package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity quota and its current status. */
public final class LiquidityQuota {
    private String code;
    private String label;
    private final boolean approved;
    private final double amount;
    private final String ledgerCode;
    private String title;
    private final double approvalLimit;
    private int createdAt;
    private final boolean active;
    private final String country;
    private final String unit;
    private LiquidityQuotaStatus status;

    public LiquidityQuota(
            String code,
            String label,
            boolean approved,
            double amount,
            String ledgerCode,
            String title,
            double approvalLimit,
            int createdAt,
            boolean active,
            String country,
            String unit,
            LiquidityQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.amount = amount;
        this.ledgerCode = ledgerCode;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.createdAt = createdAt;
        this.active = active;
        this.country = country;
        this.unit = unit;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getAmount() {
        return amount;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public String getCountry() {
        return country;
    }

    public String getUnit() {
        return unit;
    }

    public LiquidityQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LiquidityQuotaStatus.WARMING;
            }
            case WARMING -> {
                return next == LiquidityQuotaStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netLoad() {
        return Math.round((amount - (double) createdAt) * 100.0) / 100.0;
    }

    public LiquidityQuota copy() {
        return new LiquidityQuota(
                code,
                label,
                approved,
                amount,
                ledgerCode,
                title,
                approvalLimit,
                createdAt,
                active,
                country,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
