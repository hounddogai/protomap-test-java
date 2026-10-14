package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;

/** A capped deferral tier. Its code is unique within a tenant. */
public final class CappedDeferralTier {
    private String code;
    private final String label;
    private double cost;
    private String externalRef;
    private final boolean pinned;
    private CappedDeferralTierStatus status;

    public CappedDeferralTier(
            String code,
            String label,
            double cost,
            String externalRef,
            boolean pinned,
            CappedDeferralTierStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.externalRef = externalRef;
        this.pinned = pinned;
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

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public boolean isPinned() {
        return pinned;
    }

    public CappedDeferralTierStatus getStatus() {
        return status;
    }

    public void setStatus(CappedDeferralTierStatus status) {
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

    public boolean canMoveTo(CappedDeferralTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CappedDeferralTierStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CappedDeferralTierStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedDeferralTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped deferral tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return cost;
    }

    public CappedDeferralTier copy() {
        return new CappedDeferralTier(code, label, cost, externalRef, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
