package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.text.Text;

/** A capital call claim as the capital call team keeps it. */
public final class CapitalCallClaim {
    private final String code;
    private final String title;
    private final double discount;
    private final String category;
    private final boolean pinned;
    private final String counterparty;
    private final double fxRate;
    private CapitalCallClaimStatus status;

    public CapitalCallClaim(
            String code,
            String title,
            double discount,
            String category,
            boolean pinned,
            String counterparty,
            double fxRate,
            CapitalCallClaimStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.category = category;
        this.pinned = pinned;
        this.counterparty = counterparty;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCategory() {
        return category;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getFxRate() {
        return fxRate;
    }

    public CapitalCallClaimStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallClaimStatus status) {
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

    public boolean canMoveTo(CapitalCallClaimStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CapitalCallClaimStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == CapitalCallClaimStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == CapitalCallClaimStatus.REOPENED || next == CapitalCallClaimStatus.ARCHIVED;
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

    public void moveTo(CapitalCallClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netExposure() {
        return Math.round((fxRate + discount) * 100.0) / 100.0;
    }

    public CapitalCallClaim copy() {
        return new CapitalCallClaim(code, title, discount, category, pinned, counterparty, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
