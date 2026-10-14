package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.text.Text;

/** A primary purchase card snapshot. Its code is unique within a tenant. */
public final class PrimaryPurchaseCardSnapshot {
    private String code;
    private String name;
    private final String reviewer;
    private final double margin;
    private final int quantity;
    private final boolean visible;
    private PrimaryPurchaseCardSnapshotStatus status;

    public PrimaryPurchaseCardSnapshot(
            String code,
            String name,
            String reviewer,
            double margin,
            int quantity,
            boolean visible,
            PrimaryPurchaseCardSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.margin = margin;
        this.quantity = quantity;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isVisible() {
        return visible;
    }

    public PrimaryPurchaseCardSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryPurchaseCardSnapshotStatus status) {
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

    public boolean canMoveTo(PrimaryPurchaseCardSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PrimaryPurchaseCardSnapshotStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PrimaryPurchaseCardSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PrimaryPurchaseCardSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary purchase card snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedVolume() {
        return Math.round(((double) quantity - margin) * 100.0) / 100.0;
    }

    public PrimaryPurchaseCardSnapshot copy() {
        return new PrimaryPurchaseCardSnapshot(code, name, reviewer, margin, quantity, visible, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
