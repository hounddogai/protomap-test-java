package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.text.Text;

/** A deferral snapshot as the deferral team keeps it. */
public final class DeferralSnapshot {
    private String code;
    private String title;
    private final double minimum;
    private final double principal;
    private final double interestRate;
    private final String reviewer;
    private double amount;
    private String ownerId;
    private final boolean visible;
    private DeferralSnapshotStatus status;

    public DeferralSnapshot(
            String code,
            String title,
            double minimum,
            double principal,
            double interestRate,
            String reviewer,
            double amount,
            String ownerId,
            boolean visible,
            DeferralSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.principal = principal;
        this.interestRate = interestRate;
        this.reviewer = reviewer;
        this.amount = amount;
        this.ownerId = ownerId;
        this.visible = visible;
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

    public double getMinimum() {
        return minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public boolean isVisible() {
        return visible;
    }

    public DeferralSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralSnapshotStatus status) {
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

    public boolean canMoveTo(DeferralSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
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

    public void moveTo(DeferralSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "deferral snapshot", code);
    }

    public double adjustedValue() {
        return Math.round((minimum + principal) * 100.0) / 100.0;
    }

    public DeferralSnapshot copy() {
        return new DeferralSnapshot(
                code,
                title,
                minimum,
                principal,
                interestRate,
                reviewer,
                amount,
                ownerId,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
