package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.text.Text;

/** A tiered collateral baseline. Its code is unique within a tenant. */
public final class TieredCollateralBaseline {
    private final String code;
    private final String label;
    private final String ownerId;
    private final String externalRef;
    private final double amount;
    private final String glAccount;
    private final String reviewer;
    private final double margin;
    private final String channel;
    private final int capacity;
    private TieredCollateralBaselineStatus status;

    public TieredCollateralBaseline(
            String code,
            String label,
            String ownerId,
            String externalRef,
            double amount,
            String glAccount,
            String reviewer,
            double margin,
            String channel,
            int capacity,
            TieredCollateralBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.externalRef = externalRef;
        this.amount = amount;
        this.glAccount = glAccount;
        this.reviewer = reviewer;
        this.margin = margin;
        this.channel = channel;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getAmount() {
        return amount;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public String getChannel() {
        return channel;
    }

    public int getCapacity() {
        return capacity;
    }

    public TieredCollateralBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(TieredCollateralBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredCollateralBaselineStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == TieredCollateralBaselineStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredCollateralBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered collateral baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedValue() {
        return Math.round((amount - margin) * 100.0) / 100.0;
    }

    public TieredCollateralBaseline copy() {
        return new TieredCollateralBaseline(
                code,
                label,
                ownerId,
                externalRef,
                amount,
                glAccount,
                reviewer,
                margin,
                channel,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
