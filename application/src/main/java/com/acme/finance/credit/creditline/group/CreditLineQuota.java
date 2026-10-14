package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;

/** A credit line quota as the credit line team keeps it. */
public final class CreditLineQuota {
    private String code;
    private String title;
    private final boolean approved;
    private final double fxRate;
    private final double score;
    private final double discount;
    private final String counterparty;
    private CreditLineQuotaStatus status;

    public CreditLineQuota(
            String code,
            String title,
            boolean approved,
            double fxRate,
            double score,
            double discount,
            String counterparty,
            CreditLineQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.fxRate = fxRate;
        this.score = score;
        this.discount = discount;
        this.counterparty = counterparty;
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

    public boolean isApproved() {
        return approved;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getScore() {
        return score;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public CreditLineQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineQuotaStatus status) {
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

    public boolean canMoveTo(CreditLineQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == CreditLineQuotaStatus.READY || next == CreditLineQuotaStatus.DRAINING;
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

    public void moveTo(CreditLineQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((score - fxRate) * 100.0) / 100.0;
    }

    public CreditLineQuota copy() {
        return new CreditLineQuota(code, title, approved, fxRate, score, discount, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
