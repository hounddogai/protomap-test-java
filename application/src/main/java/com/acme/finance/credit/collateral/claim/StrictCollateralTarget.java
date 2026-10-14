package com.acme.finance.credit.collateral.claim;

import com.acme.finance.kit.text.Text;

/** A strict collateral target as the collateral team keeps it. */
public final class StrictCollateralTarget {
    private final String code;
    private final String name;
    private final int sequence;
    private final String entityCode;
    private final String counterparty;
    private final boolean approved;
    private final String category;
    private StrictCollateralTargetStatus status;

    public StrictCollateralTarget(
            String code,
            String name,
            int sequence,
            String entityCode,
            String counterparty,
            boolean approved,
            String category,
            StrictCollateralTargetStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.entityCode = entityCode;
        this.counterparty = counterparty;
        this.approved = approved;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getSequence() {
        return sequence;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCategory() {
        return category;
    }

    public StrictCollateralTargetStatus getStatus() {
        return status;
    }

    public void setStatus(StrictCollateralTargetStatus status) {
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

    public boolean canMoveTo(StrictCollateralTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StrictCollateralTargetStatus.EXPIRED;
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
                return next == StrictCollateralTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictCollateralTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict collateral target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "strict collateral target", code);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public StrictCollateralTarget copy() {
        return new StrictCollateralTarget(code, name, sequence, entityCode, counterparty, approved, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
