package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;

/** A pending commitment window as the commitment team keeps it. */
public final class PendingCommitmentWindow {
    private final String code;
    private final String label;
    private final double principal;
    private final double minimum;
    private int startsAt;
    private final String counterparty;
    private final int expiresAt;
    private final boolean active;
    private final double weight;
    private final String category;
    private PendingCommitmentWindowStatus status;

    public PendingCommitmentWindow(
            String code,
            String label,
            double principal,
            double minimum,
            int startsAt,
            String counterparty,
            int expiresAt,
            boolean active,
            double weight,
            String category,
            PendingCommitmentWindowStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.minimum = minimum;
        this.startsAt = startsAt;
        this.counterparty = counterparty;
        this.expiresAt = expiresAt;
        this.active = active;
        this.weight = weight;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public boolean isActive() {
        return active;
    }

    public double getWeight() {
        return weight;
    }

    public String getCategory() {
        return category;
    }

    public PendingCommitmentWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCommitmentWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingCommitmentWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PendingCommitmentWindowStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PendingCommitmentWindowStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingCommitmentWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending commitment window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((minimum - weight) * 100.0) / 100.0;
    }

    public PendingCommitmentWindow copy() {
        return new PendingCommitmentWindow(
                code,
                label,
                principal,
                minimum,
                startsAt,
                counterparty,
                expiresAt,
                active,
                weight,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
