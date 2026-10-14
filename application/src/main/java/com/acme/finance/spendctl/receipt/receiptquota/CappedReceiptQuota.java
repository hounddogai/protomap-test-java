package com.acme.finance.spendctl.receipt.receiptquota;

import com.acme.finance.kit.text.Text;

/** One capped receipt quota, with what the planners need to act on it. */
public final class CappedReceiptQuota {
    private final String code;
    private String name;
    private int expiresAt;
    private final double fxRate;
    private final boolean approved;
    private CappedReceiptQuotaStatus status;

    public CappedReceiptQuota(
            String code,
            String name,
            int expiresAt,
            double fxRate,
            boolean approved,
            CappedReceiptQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.fxRate = fxRate;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public CappedReceiptQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(CappedReceiptQuotaStatus status) {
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

    public boolean canMoveTo(CappedReceiptQuotaStatus next) {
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
                return next == CappedReceiptQuotaStatus.REJECTED;
            }
            case REJECTED -> {
                return next == CappedReceiptQuotaStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CappedReceiptQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped receipt quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedLoad() {
        return Math.round((double) expiresAt * fxRate * 100.0) / 100.0;
    }

    public CappedReceiptQuota copy() {
        return new CappedReceiptQuota(code, name, expiresAt, fxRate, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
