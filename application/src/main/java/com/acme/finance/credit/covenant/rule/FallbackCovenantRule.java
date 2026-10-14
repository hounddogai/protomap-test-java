package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.text.Text;

/** The record of a fallback covenant rule and its current status. */
public final class FallbackCovenantRule {
    private final String code;
    private final String title;
    private final int quantity;
    private final String ledgerCode;
    private final String region;
    private final boolean pinned;
    private final double cost;
    private final String description;
    private final String fiscalPeriod;
    private int expiresAt;
    private final double amount;
    private FallbackCovenantRuleStatus status;

    public FallbackCovenantRule(
            String code,
            String title,
            int quantity,
            String ledgerCode,
            String region,
            boolean pinned,
            double cost,
            String description,
            String fiscalPeriod,
            int expiresAt,
            double amount,
            FallbackCovenantRuleStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.ledgerCode = ledgerCode;
        this.region = region;
        this.pinned = pinned;
        this.cost = cost;
        this.description = description;
        this.fiscalPeriod = fiscalPeriod;
        this.expiresAt = expiresAt;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getRegion() {
        return region;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getCost() {
        return cost;
    }

    public String getDescription() {
        return description;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getAmount() {
        return amount;
    }

    public FallbackCovenantRuleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCovenantRuleStatus status) {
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

    public boolean canMoveTo(FallbackCovenantRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FallbackCovenantRuleStatus.COMPLETED || next == FallbackCovenantRuleStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FallbackCovenantRuleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackCovenantRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback covenant rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netValue() {
        return Math.round(((double) expiresAt - (double) quantity) * 100.0) / 100.0;
    }

    public FallbackCovenantRule copy() {
        return new FallbackCovenantRule(
                code,
                title,
                quantity,
                ledgerCode,
                region,
                pinned,
                cost,
                description,
                fiscalPeriod,
                expiresAt,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
